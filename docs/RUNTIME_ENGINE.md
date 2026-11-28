# Runtime Linux — plano de implementação

## Decisão técnica

O ddLinux terá runtime próprio e isolado no armazenamento privado do próprio app. Não acessará diretórios privados de outros aplicativos nem tentará contornar permissões Android. A integração com DroidDeck permanece suspensa até existir uma API pública documentada.

A primeira plataforma-alvo é Android ARM64 (arm64-v8a). A camada de execução será baseada em PRoot compilado para Android, com o binário host empacotado em jniLibs/arm64-v8a (não executado a partir de filesDir, devido às restrições W^X/SELinux do Android moderno). A distribuição Linux ficará em filesDir/linux/rootfs.

## Restrições que orientam a implementação

- PRoot oferece uma visão de filesystem estilo chroot sem root, mas não fornece isolamento de kernel, namespaces, systemd ou privilégios reais.
- O Android pode bloquear execução de binários armazenados em diretórios graváveis do app. O executável host do runtime precisa ser instalado como biblioteca nativa no APK.
- Compatibilidade depende de versão do Android, kernel, SELinux e seccomp; não se pode presumir que PRoot funcione em todos os aparelhos.
- O rootfs e os pacotes convidados serão código executável não confiável. A instalação deverá usar HTTPS, hashes publicados e extração contra path traversal.
- Nenhum comando de pacote ou script remoto será executado automaticamente sem ação explícita do usuário.

## Estado implementado

LinuxRuntime.inspect() faz diagnóstico somente leitura:
- confirma ABI ARM64;
- procura o motor nativo em nativeLibraryDir;
- verifica a presença do rootfs no diretório privado do ddLinux;
- verifica os arquivos mínimos /etc/os-release e /bin/sh.

Ele ainda **não executa** comandos Linux. O estado READY significa apenas que os pré-requisitos de arquivos foram encontrados; testes reais de execução serão uma etapa separada.

## Próximas etapas

1. Selecionar e compilar uma implementação PRoot Android ARM64 com licença compatível e fontes completas.
2. Integrar loader e bibliotecas nativas, incluindo compatibilidade com targetSdk 35.
3. Criar instalador de rootfs ARM64 com download retomável, SHA-256, extração segura e cancelamento.
4. Implementar sessão/processo em foreground service, logs e encerramento limpo.
5. Validar uname, shell, DNS, rede, permissões e instalação de um pacote mínimo em dispositivos reais.
6. Só então ligar a instalação/execução do catálogo Flathub.

## Referências técnicas

- Termux PRoot: https://github.com/termux/proot
- PRoot-Distro e limitações: https://github.com/termux/proot-distro
- Restrições de execução Android e solução de empacotamento nativo: https://github.com/DroidNative/DroidNativeApp/blob/main/docs/architecture.md
