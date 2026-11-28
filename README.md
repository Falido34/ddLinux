# ddLinux

Aplicativo Android independente para descobrir, instalar e executar aplicativos Linux por meio de um runtime Linux compatível.

**Estado atual: protótipo 0.1.0.** A interface inicial está no repositório; o catálogo é demonstrativo e ainda não instala nem executa aplicativos Linux.

## Objetivos
- Catálogo Flathub/AppStream com filtro ARM64/aarch64.
- Instalação, atualização, remoção e execução delegadas a uma API pública do runtime.
- Importação de AppImage pelo Storage Access Framework.
- Adaptador controlado para pacotes do sistema/Pacman.

## Requisitos
- Android 8.0 (API 26) ou superior.
- JDK 17 e Android SDK 35.

## Build
Abra o projeto no Android Studio, aguarde a sincronização do Gradle e execute a configuração app.

## Integração com runtime
A loja consulta o catálogo público do Flathub e filtra builds ARM64. A instalação real ainda depende de uma API pública autorizada do runtime. Veja [RUNTIME_INTEGRATION.md](docs/RUNTIME_INTEGRATION.md).

## Segurança
ddLinux não acessa diretórios privados de outros aplicativos nem executa comandos arbitrários em shells privados. A integração será feita somente por IPC/API pública documentada e autorizada.

Projeto independente, não oficial e sem afiliação com DroidDeck. Licença Apache-2.0.
