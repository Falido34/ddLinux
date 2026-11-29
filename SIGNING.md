# Permanent Android APK signing

ddLinux debug and release APKs are both signed with the same permanent key in CI. This is required for Android to accept every new APK as an update to the installed app.

## Create the key once

Run this on a trusted computer with Java 17+:

```bash
keytool -genkeypair -v -keystore ddlinux-release.jks -alias ddlinux -keyalg RSA -keysize 4096 -validity 10000
```

Choose a strong keystore password and key password. Keep the `ddlinux-release.jks` file in a safe private backup. Never commit it to Git.

Encode the keystore as one Base64 line:

- Linux: `base64 -w 0 ddlinux-release.jks`
- macOS: `base64 < ddlinux-release.jks | tr -d '\n'`
- PowerShell: `[Convert]::ToBase64String([IO.File]::ReadAllBytes("ddlinux-release.jks"))`

## Add repository Actions secrets

In GitHub, open **Falido34/ddLinux → Settings → Secrets and variables → Actions → New repository secret** and create:

| Secret name | Value |
| --- | --- |
| `ANDROID_KEYSTORE_BASE64` | Base64 output from the command above |
| `ANDROID_KEYSTORE_PASSWORD` | Keystore password |
| `ANDROID_KEY_ALIAS` | `ddlinux` |
| `ANDROID_KEY_PASSWORD` | Key password |

Do not share these values or commit them. Do not generate a new key for later releases.

## Build and update

After all four secrets are configured, push a commit or run **Android CI** with **Run workflow**. The workflow signs both APK variants with the same key and increments `versionCode`. Install the signed APK over the previous build; do not uninstall the app.

## Important migration note

Older CI debug APKs may have been signed with temporary runner-generated debug keys. Android cannot update an app signed with a different key. The permanent key makes all future CI APKs mutually updateable, but it cannot recreate the private key from an older APK certificate. Do not uninstall an existing installation until its private Linux data has been safely exported or migrated.
