package dev.ddlinux.app.runtime

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.ServiceInfo
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.ForegroundInfo
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import kotlinx.coroutines.CancellationException

class RootfsInstallWorker(
    appContext: Context,
    params: WorkerParameters
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        RuntimeLog.write(applicationContext, "INFO", "Worker de instalação iniciado. id=$id attempt=$runAttemptCount")
        return try {
            setForeground(foregroundInfo("Preparando instalação do Linux…"))
            val result = RootfsInstaller(applicationContext).install { stage ->
                RuntimeLog.write(applicationContext, "INFO", stage)
                setProgress(workDataOf(KEY_STAGE to stage))
                setForeground(foregroundInfo(stage))
            }
            if (result.success) {
                RuntimeLog.write(applicationContext, "INFO", result.message)
                Result.success(workDataOf(KEY_RESULT to result.message))
            } else {
                RuntimeLog.write(applicationContext, "ERROR", result.message)
                Result.failure(workDataOf(KEY_RESULT to result.message))
            }
        } catch (cancelled: CancellationException) {
            RuntimeLog.write(applicationContext, "WARN", "Instalação cancelada.", cancelled)
            throw cancelled
        } catch (error: Exception) {
            RuntimeLog.write(applicationContext, "FATAL", "Falha não tratada no worker.", error)
            Result.failure(workDataOf(
                KEY_RESULT to "${error.javaClass.simpleName}: ${error.message ?: "Falha inesperada."}"
            ))
        }
    }

    private fun foregroundInfo(message: String): ForegroundInfo {
        val manager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            manager.createNotificationChannel(
                NotificationChannel(CHANNEL_ID, "Instalação do Linux", NotificationManager.IMPORTANCE_LOW)
            )
        }
        val notification = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_sys_download)
            .setContentTitle("ddLinux — instalando runtime")
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setProgress(0, 0, true)
            .build()

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            ForegroundInfo(NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC)
        } else {
            ForegroundInfo(NOTIFICATION_ID, notification)
        }
    }

    companion object {
        const val UNIQUE_WORK_NAME = "ddlinux-rootfs-install"
        const val KEY_STAGE = "stage"
        const val KEY_RESULT = "result"
        private const val CHANNEL_ID = "ddlinux_rootfs_install"
        private const val NOTIFICATION_ID = 4107
    }
}
