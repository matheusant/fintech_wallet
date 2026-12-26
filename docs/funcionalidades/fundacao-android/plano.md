# Plano técnico da Fundação Android

## Linha de base

| Comando | Resultado |
| --- | --- |
| `gradlew.bat --version` | Gradle 9.6.0 com JetBrains Runtime 25.0.4.1 no launcher e Java 25 no daemon. |
| `gradlew.bat :app:assembleDebug :app:testDebugUnitTest` | APK de depuração gerado e 1 teste unitário do template aprovado. |
| `gradlew.bat :app:assembleDebugAndroidTest` | APK de testes gerado. |

O Wrapper inicialmente tentou criar um lock em `C:\.gradle` sem permissão.
A execução seguinte usou o cache do usuário e o JDK do Android Studio
por meio de variáveis do processo. O build informou que empacotou
`libandroidx.graphics.path.so` sem remover os símbolos.

## Configuração e fluxo de estado

- Manter Gradle 9.6.0, AGP 9.5.0, Kotlin 2.2.10, Compose BOM 2026.02.01
  e os níveis de SDK existentes. O [guia do Hilt](https://developer.android.com/training/dependency-injection/hilt-android#setup)
  orienta usar Java 17 como alvo de compilação. O daemon continua com Java 25.
- Declarar no Version Catalog Hilt 2.59.2 e KSP 2.3.9 para gerar a injeção.
  Usar Lifecycle 2.9.4 para o ViewModel e a coleta de estado com ciclo de
  vida, e Coroutines 1.10.2 para o `StateFlow`.
- Registrar `FintechWalletApplication` no manifesto e inicializar o
  ViewModel na `MainActivity` por meio da fábrica do Hilt. A tela Compose
  recebe o estado observado pela atividade e encaminha o toque ao
  ViewModel, que alterna a visibilidade da explicação. Os textos ficam
  nos recursos em português do Brasil.
- Manter a apresentação em `ui/demo` dentro de `:app`, com `DemoScreen`,
  `DemoViewModel` e `DemoUiState`. A tela recebe `onAboutClick` e o ViewModel
  executa `toggleExplanation`, alternando `isExplanationVisible`, que começa
  como falso.
- Usar identificadores em inglês para recursos e testes. Os recursos
  `demo_environment`, `demo_about_button` e `demo_explanation` mantêm os
  valores em português do Brasil. Os testes ficam em `ui/demo` nos
  respectivos conjuntos de código, como `DemoViewModelTest` e
  `DemoInstrumentedTest`.

## Verificação

Compilar os APKs, executar o teste unitário da transição de estado e
rodar o teste instrumentado com a atividade real. Conferir a tela nos
temas claro e escuro, inclusive sem conexão. As evidências por requisito
estão no [registro de tarefas](tarefas.md).
