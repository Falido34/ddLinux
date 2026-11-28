# Decisão de build do PRoot para Android

## Resultado da investigação

O PRoot oficial usado pelo Termux é distribuído sob GPL-2.0 (arquivo `COPYING`). O pacote Termux atual declara a mesma licença e compila a partir do código-fonte, incluindo dependências Android específicas. O ddLinux não deve redistribuir um executável sem manter os avisos de copyright, a licença e a forma correspondente de obter o código-fonte.

Foram avaliadas duas referências de build:

- `green-green-avk/build-proot-android`: scripts de build sob MIT, mas o `config` original seleciona Android API 21. Isso não é suficiente para a compatibilidade pretendida: builds sem `process_vm_readv` podem falhar ao iniciar processos em kernels Android recentes.
- `ahmed-alnassif/proot`: projeto de build automatizado que declara NDK r29, múltiplas ABIs e talloc estático. É uma referência mais recente, mas o ddLinux precisa reproduzir o build a partir de fontes fixadas e auditar todas as licenças/avisos das dependências antes de distribuir o artefato.

## Requisito técnico obrigatório

O PRoot Android ARM64 deve ser compilado com API 23 ou superior e com `process_vm_readv` habilitado. O teste de aceitação inicial é executar o PRoot no próprio Android e iniciar um comando mínimo dentro do rootfs; apenas compilar o APK não comprova que o mecanismo ptrace funciona.

A arquitetura de empacotamento para APK pode usar um executável PRoot preparado com o modo `USERLAND` e nomes terminados em `.so` dentro de `jniLibs/arm64-v8a`. O sufixo é uma exigência de empacotamento Android, não prova de que o arquivo seja uma biblioteca JNI. O launcher só será implementado depois de validar o formato ELF, o loader acompanhante e a execução real no Android.

## Critérios antes de integrar

1. Fixar versão/tag e SHA-256 de todas as fontes baixadas.
2. Construir para ARM64 com API 23+ no CI, sem baixar binários prontos de terceiros.
3. Preservar `COPYING`, avisos de copyright e fontes correspondentes do PRoot e dependências.
4. Inspecionar os artefatos com `readelf` e validar dependências ELF/loader.
5. Executar smoke test em Android real: versão do PRoot, shell no rootfs e encerramento do processo.
6. Só depois ativar instalação de rootfs e integração com o catálogo.

## Referências

- PRoot oficial: https://github.com/termux/proot
- Receita atual do pacote Termux (GPL-2.0): https://github.com/termux/termux-packages/blob/master/packages/proot/build.sh
- Diagnóstico de `process_vm_readv` e API 23: https://localdesktop.github.io/docs/developer/bug-cheat-sheet/device-unsupported/
- Scripts de build Android (MIT; requer adaptação de API): https://github.com/green-green-avk/build-proot-android
- Build automatizado NDK r29: https://github.com/ahmed-alnassif/proot
