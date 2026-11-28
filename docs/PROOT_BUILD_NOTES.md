# Decisão de build do PRoot para Android

## Resultado da investigação

O PRoot oficial usado pelo Termux é distribuído sob GPL-2.0 (arquivo `COPYING`). O pacote Termux atual declara a mesma licença e compila a partir do código-fonte, incluindo dependências Android específicas. O ddLinux não deve redistribuir um executável sem manter os avisos de copyright, a licença e a forma correspondente de obter o código-fonte.

Foram avaliadas duas referências de build:

- `green-green-avk/build-proot-android`: scripts de build sob MIT, mas o `config` original seleciona Android API 21. Isso não é suficiente para a compatibilidade pretendida: builds sem `process_vm_readv` podem falhar ao iniciar processos em kernels Android recentes.
- `ahmed-alnassif/proot`: projeto de build automatizado que declara NDK r29, múltiplas ABIs e talloc estático. É uma referência mais recente, mas o ddLinux precisa reproduzir o build a partir de fontes fixadas e auditar todas as licenças/avisos das dependências antes de distribuir o artefato.

## Requisito técnico obrigatório

O PRoot Android ARM64 deve ser compilado com API 23 ou superior e com `process_vm_readv` habilitado. O teste de aceitação inicial é executar o PRoot no próprio Android e iniciar um comando mínimo dentro do rootfs; apenas compilar o APK não comprova que o mecanismo ptrace funciona.

A arquitetura de empacotamento para APK pode usar um executável PRoot preparado com o modo `USERLAND` e nomes terminados em `.so` dentro de `jniLibs/arm64-v8a`. O sufixo é uma exigência de empacotamento Android, não prova de que o arquivo seja uma biblioteca JNI. O launcher só será implementado depois de validar o formato ELF, o loader acompanhante e a execução real no Android.

## Build automatizado adicionado

O repositório agora contém `runtime/build-proot.sh`, que:

- fixa o commit do PRoot Termux `7266fb3e8516535682f5a9c8f3a7e70f6506eddb`;
- baixa talloc 2.4.3 e valida o SHA-256 antes de extrair;
- compila PRoot e loaders ARM64 com Android NDK e API 28;
- instala os executáveis em `app/src/main/jniLibs/arm64-v8a`;
- inclui as licenças e a identificação das fontes em `app/src/main/assets/licenses`;
- valida a arquitetura ELF e falha se talloc aparecer como dependência dinâmica.

O workflow Android instala o NDK 28.2 e executa esse script antes do Gradle. O Gradle limita o APK à ABI ARM64 e habilita a extração legada de bibliotecas nativas para que o Android disponibilize os arquivos executáveis em `nativeLibraryDir`.

## Critérios antes de habilitar o runtime

1. A compilação nativa no CI deve terminar sem erros e produzir PRoot e loaders ARM64.
2. Inspecionar os artefatos com `readelf` e validar dependências ELF/loader.
3. Executar smoke test em Android real: versão do PRoot, shell no rootfs e encerramento do processo.
4. Só depois ativar instalação de rootfs e integração com o catálogo.

A compilação no GitHub Actions comprova apenas a geração dos artefatos; não comprova que ptrace, seccomp e o loader funcionem no aparelho.

## Referências

- PRoot oficial: https://github.com/termux/proot
- Receita atual do pacote Termux (GPL-2.0): https://github.com/termux/termux-packages/blob/master/packages/proot/build.sh
- Diagnóstico de `process_vm_readv` e API 23: https://localdesktop.github.io/docs/developer/bug-cheat-sheet/device-unsupported/
- Scripts de build Android (MIT; requer adaptação de API): https://github.com/green-green-avk/build-proot-android
- Build automatizado NDK r29: https://github.com/ahmed-alnassif/proot
