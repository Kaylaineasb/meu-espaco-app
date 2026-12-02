# Meu Espaço

Um aplicativo Android pessoal para acompanhar finanças por mês, organizar tarefas e registrar leituras. Os dados são armazenados no aparelho; não há cadastro de usuário nem sincronização automática com servidor.

## Funcionalidades

- **Financeiro:** recebimentos, saldo da conta, cofrinhos, FIIs, cartões, balanço, gráficos, metas com prazo opcional e campos monetários em reais. Para informar R$ 19,89, digite `1989`.
- **Meu Dia:** checklist, tarefas recorrentes, lembretes opcionais, edição de ocorrências e calendário de histórico.
- **Livros:** nome, autor, ano, estrelas, capa opcional e diário de leitura.
- **Personalização:** nome da pessoa e do espaço, tema claro ou escuro e cor principal.
- **Backup manual:** exportação e restauração de um arquivo JSON, incluindo rascunhos e capas. O arquivo **não é criptografado**.

## Como o projeto está organizado

- `app/src/main/java/br/com/meuespaco/`: atividade Android, agendamento de lembretes e backup.
- `app/src/main/assets/`: interface em HTML, CSS e JavaScript, exibida em uma WebView local.
- `app/src/main/res/`: recursos Android, incluindo o ícone.
- `test-*.cjs`: verificações simuladas de partes da lógica, executadas com Node.js; não substituem testes em um dispositivo Android.

## Abrir e compilar

Pré-requisitos: Android Studio com suporte ao Android Gradle Plugin 8.7, JDK 17, Android SDK Platform 35 e Gradle 8.9. O aplicativo requer Android 8.0 (API 26) ou superior.

1. Instale o [Gradle 8.9](https://gradle.org/releases/) e confirme que `gradle --version` funciona no terminal. Este pacote **não inclui o Gradle Wrapper**.
2. Na pasta do projeto, execute `gradle wrapper --gradle-version 8.9`. Esse comando cria o wrapper; revise seus arquivos antes de publicá-los no repositório.
3. Abra a pasta no Android Studio e aguarde a sincronização. Na primeira vez, o Gradle precisa acessar a internet para baixar componentes.
4. Conecte um celular ou configure um emulador. Para gerar uma versão de teste, execute `gradlew.bat assembleDebug` no Windows ou `./gradlew assembleDebug` no macOS/Linux.
5. O APK de teste fica em `app/build/outputs/apk/debug/`.

Estas configurações Gradle foram preparadas para o código fornecido, mas **não foram compiladas e testadas neste ambiente**. O APK da versão 13 foi gerado por outro processo. Se houver erro na primeira sincronização, revise as versões de SDK, JDK, Gradle e plugin.

### Atualizar uma instalação existente

Um APK de debug normalmente é assinado com uma chave de depuração diferente e não atualiza o app já instalado. Para uma atualização que preserve a instalação existente:

1. Mantenha `applicationId 'br.com.meuespaco'` e aumente `versionCode` a cada versão; a versão fornecida é `13`.
2. Gere um APK de release assinado com **a mesma chave privada** usada na versão instalada. No Android Studio, use **Build → Generate Signed Bundle / APK** e informe o arquivo `.jks`, o alias e as senhas fornecidos separadamente à proprietária do app.
3. Instale o APK assinado sobre a versão anterior, sem desinstalá-la. Confira os dados depois de atualizar.

Não inclua a chave, suas senhas ou backups pessoais no GitHub. Guarde cópias seguras da chave e dos dados. O backup e a restauração ainda precisam ser testados em aparelhos reais antes de serem considerados confiáveis. Veja a [documentação sobre atualizações de aplicativos](https://developer.android.com/google/play/app-updates) e [assinatura](https://developer.android.com/studio/publish/app-signing).

## Testes simulados

Com Node.js instalado, na raiz do projeto:

```sh
node test-goals.cjs
node test-history.cjs
node test-task-edit.cjs
node test-form-drafts.cjs
node test-personal.cjs
node test-reading-diary.cjs
node test-money-input.cjs
```

É necessário testar separadamente em Android: instalação/atualização, armazenamento após reiniciar, escolha de capas, notificações, backup e restauração. Os lembretes podem sofrer atraso devido à economia de bateria.

## Limitações atuais

- A compilação usa `targetSdk 28` para manter o comportamento da versão existente; isso precisa ser atualizado e testado antes de uma possível publicação na Google Play.
- Os dados e backups não são criptografados pelo aplicativo. Não publique arquivos exportados nem dados reais no repositório.
- A restauração substitui os dados locais após confirmação; não há mesclagem automática.
- Ainda não há licença de código definida neste pacote. Escolha uma licença antes de aceitar contribuições ou permitir usos específicos.

