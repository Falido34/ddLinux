# Integração com runtimes Linux

## DroidDeck: estado da investigação

O código público do DroidDeck usa Flathub/Flatpak no runtime ARM64 e importa AppImages ARM64. A documentação técnica está em:
https://github.com/Droid-Deck/DroidDeck/blob/main/docs/development/flatpak.md

A integração interna atual não é uma API pública de terceiros:
- O ContentProvider `com.droiddeck.launcher.agent` é exportado, mas protegido por `android.permission.DUMP`.
- O próprio provider rejeita chamadas de UIDs diferentes sem essa permissão.
- `android.permission.DUMP` é uma permissão de sistema/assinatura; um app comum instalado pelo usuário não pode simplesmente solicitá-la.
- Os comandos Flatpak/AppImage executam dentro do sandbox/runtime privado do DroidDeck. ddLinux não pode acessar esse diretório privado diretamente.

Portanto, ddLinux não tentará contornar a proteção, usar shell privado, copiar arquivos para diretórios internos nem chamar comandos por acessibilidade.

## Caminho de integração correto

1. Manter a loja Flathub independente, pesquisando apenas builds `aarch64`.
2. Solicitar ao projeto upstream uma API/IPC oficial para apps de terceiros, com assinatura/consentimento e operações limitadas.
3. Implementar um adaptador `RuntimeBridge` somente quando houver contrato público documentado.
4. Até lá, deixar instalação, atualização, remoção e execução desabilitadas e explicar o motivo na interface.

## Alternativas futuras

Se não existir API pública, será necessário um runtime próprio para ddLinux. Isso é um projeto separado: rootfs ARM64, Flatpak, configuração de GPU/áudio, execução de AppImage e gerenciamento seguro de pacotes. Não é correto assumir que o rootfs do DroidDeck possa ser reutilizado entre aplicativos Android.
