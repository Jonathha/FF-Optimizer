# FF Optimizer — código Android

Código do FF Optimizer com a tela de KEY, Home, Game Space nativo, biblioteca de jogos e testes de toque da versão integrada. Partes da interface e do runtime vêm do acervo Zayon do mantenedor. As bibliotecas nativas distribuídas como binário não são apresentadas como código-fonte.

## Build de desenvolvimento

Use JDK 21, Gradle 9.3.1, SDK Android 36.1, Build Tools 36.0.0, NDK 27.2.12479018, CMake 3.22.1 e os targets Rust para Android listados em `app/build.gradle.kts`.

```sh
gradle :app:assembleDebug
```

O Gradle gera uma chave de depuração local. O APK de desenvolvimento não é uma distribuição oficial e não é aceito pelo servidor de produção. O servidor verifica o pacote, a assinatura, a versão e o hash dos APKs oficiais. As chaves presentes em `keys/` servem apenas para verificação ou criptografia de dados enviados ao servidor; não assinam nem liberam APKs.

A compilação de release, assinatura, distribuição e os segredos do servidor são mantidos separadamente. Nenhum APK pré-compilado, keystore ou workflow oficial de publicação é distribuído neste repositório.
