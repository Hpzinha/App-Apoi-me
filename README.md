# App Apoi-me

Aplicativo Android desenvolvido em Java para apoiar a divulgação e a consulta de serviços. O projeto reúne telas de acesso e cadastro, navegação por serviços e categorias, anúncios, histórico e chat, com integração a uma API REST para operações de usuários e serviços.

## Objetivo

Disponibilizar uma experiência móvel para explorar serviços e interagir com recursos relacionados a usuários, anúncios e conversas. A descrição funcional detalhada depende da configuração e disponibilidade da API utilizada pelo aplicativo.

## Funcionalidades identificadas

- Telas de login, cadastro e recuperação/verificação de código.
- Navegação por páginas inicial, sobre e contato.
- Consulta de serviços e categorias por API.
- Envio de novos serviços à API.
- Área de anúncios e histórico de serviços.
- Componentes de chat e mensagens.
- Menu lateral para navegação entre seções.

> As telas e operações dependentes do servidor precisam de uma API acessível e corretamente configurada para funcionar.

## Tecnologias

- **Java** — implementação das telas e lógica Android.
- **Android SDK** — aplicação nativa para Android.
- **Gradle Kotlin DSL** — configuração e build do projeto (`build.gradle.kts`).
- **Retrofit 2** e **Gson Converter** — comunicação com API REST e conversão JSON.
- **OkHttp** e **Logging Interceptor** — cliente HTTP e registro de chamadas.
- **AndroidX AppCompat**, **Activity**, **ConstraintLayout** e **Material Components** — componentes e layouts da interface.
- **JUnit** e **Espresso** — dependências para testes.

## Estrutura do projeto

```text
.
├── app/
│   ├── build.gradle.kts       # Configuração e dependências do módulo Android
│   └── src/
│       ├── main/
│       │   ├── java/com/example/tccapp/  # Activities, APIs, entidades e serviços
│       │   ├── res/                      # Layouts e recursos visuais
│       │   └── AndroidManifest.xml       # Componentes e permissões Android
│       ├── androidTest/       # Testes instrumentados
│       └── test/              # Testes locais
├── gradle/                    # Wrapper e catálogo de versões
├── build.gradle.kts           # Configuração Gradle raiz
├── settings.gradle.kts        # Configuração dos módulos
├── gradlew                    # Gradle Wrapper para Unix
└── gradlew.bat                # Gradle Wrapper para Windows
```

## Como executar

1. Clone ou baixe o repositório.
2. Abra a pasta do projeto no Android Studio e aguarde a sincronização do Gradle.
3. Configure a URL base da API no arquivo local `local.properties`, usando a chave `API_URL` esperada pelo build. Esse arquivo não deve ser compartilhado se contiver configurações privadas.
4. Execute o aplicativo em um emulador ou dispositivo Android compatível.

O módulo define `minSdk` 28 e usa `compileSdk` 36. Confira a instalação do Android SDK correspondente no Android Studio.

## Configuração da API

O build lê `API_URL` de `local.properties` e injeta seu valor na configuração `BuildConfig.BD_URL`. Configure-o com a URL base de uma instância de backend compatível com as rotas de usuários, login, verificação, serviços e categorias. O repositório não documenta uma URL pública de backend; portanto, é necessário obter essa configuração com a equipe do projeto.

## Website hospedado

Este repositório contém um aplicativo Android nativo, não um site web. Não foi identificado um endereço público de GitHub Pages ou outra hospedagem web. Para distribuir o aplicativo, publique um APK/AAB ou disponibilize-o em uma loja de aplicativos.

## Limitações e observações

- As funcionalidades ligadas a usuários e serviços dependem de uma API externa e de `API_URL` configurada localmente.
- Não foi identificado no repositório um endereço público de backend nem um pacote publicado para instalação.
- O manifesto habilita tráfego HTTP sem TLS (`usesCleartextTraffic`); para uso em produção, prefira HTTPS e revise as configurações de segurança.
- O aplicativo solicita permissão de acesso à internet.

## Licença

Nenhuma licença específica foi identificada no repositório. Consulte a pessoa autora antes de reutilizar ou redistribuir o projeto.
