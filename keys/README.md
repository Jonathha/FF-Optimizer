# Chaves e identidade do APK

Esta pasta reúne o material criptográfico público e os identificadores de confiança usados pelo projeto Android. Os nomes indicam a finalidade de cada arquivo.

## Arquivos

| Arquivo | Finalidade | Onde é usado |
|---|---|---|
| `license-verification-public-key.ed25519` | Chave pública Ed25519 que verifica autorizações assinadas pelo Worker. | Gradle incorpora o valor no APK. Não é secreta. |
| `report-encryption-public-key.pem` | Chave pública RSA-3072 que protege a chave AES de cada relatório de integridade. | Incorporada ao APK; somente a chave privada correspondente no Worker decifra o relatório. |
| `release-signing-certificate.sha256` | Fingerprint SHA-256 do certificado Release autorizado. | Gradle e workflow de Release validam a identidade do APK com o mesmo valor. |

## Como as chaves se conectam

1. O Worker assina autorizações de licença com Ed25519, derivada do segredo `KEY_SIGNING_SECRET`.
2. Este repositório contém somente a chave pública Ed25519 correspondente. O APK verifica a assinatura; não consegue emitir autorizações.
3. Para enviar o relatório de integridade, o APK cifra os dados com AES-256-GCM e protege a chave AES usando `report-encryption-public-key.pem`.
4. O Worker usa a chave privada RSA correspondente para decifrar o relatório. Essa chave privada não deve ser copiada para este repositório ou incluída no APK.
5. O fingerprint Release precisa corresponder ao certificado usado para assinar o APK e ao valor esperado pelo Worker.

## Assinatura e manutenção

- Não altere os conteúdos das chaves durante uma reorganização de arquivos.
- Não gere novas chaves Ed25519 ou RSA para corrigir caminhos.
- Uma rotação Ed25519 exige atualizar o segredo do Worker e esta chave pública como um par coordenado.
- Uma rotação RSA exige atualizar a chave pública deste diretório e a chave privada correspondente no Worker.
- A chave privada de assinatura Release não está neste diretório. O workflow de Release continua esperando o keystore de produção e suas credenciais pela configuração existente do GitHub Actions (`ANDROID_KEYSTORE_BASE64` e credenciais associadas).
- O arquivo `debug.keystore.base64` permanece na raiz por compatibilidade com o workflow Android CI atual, que o lê diretamente desse caminho e o usa somente para builds Debug; ele não substitui o keystore Release.

Os arquivos desta pasta são lidos diretamente pelo Gradle. Não copie chaves privadas do Worker para cá.
