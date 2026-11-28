# Arquitetura ddLinux

- UI: Android nativo com Kotlin e Jetpack Compose.
- Catálogo: futura integração Flathub/AppStream, filtrada para ARM64/aarch64.
- RuntimeBridge: contrato isolado para consultar status, instalar, atualizar, remover e iniciar aplicativos.
- Importação: Storage Access Framework para selecionar AppImages.

## Segurança
A integração deve usar somente IPC/API pública documentada e autorizada. Não acessar diretórios privados de outros aplicativos. Não executar comandos arbitrários vindos do catálogo. Operações Pacman devem ser explícitas e controladas; nunca iniciar atualização completa automaticamente.

## Estado atual
A interface e o catálogo de demonstração não instalam nem executam software Linux. A integração real depende de identificar uma API pública compatível com o runtime instalado.
