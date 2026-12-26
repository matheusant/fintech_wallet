# Tarefas e evidências da Fundação Android

| Tarefa | Requisitos | Evidência |
| --- | --- | --- |
| T-001 — Configurar Hilt e KSP | REQ-002, REQ-004 | O build gerou a classe base da aplicação e da atividade e a fábrica do ViewModel. O relatório de merge do manifesto confirmou Hilt 2.59.2 e Lifecycle 2.9.4. |
| T-002 — Implementar a tela provisória | REQ-001, REQ-002, REQ-003 | A atividade abriu no emulador API 34 em modo avião e sem rede padrão. As capturas dos temas claro e escuro foram inspecionadas. A revisão confirmou que o ViewModel concentra a mudança de estado e a tela apenas renderiza e encaminha a ação dentro de `:app`. |
| T-003 — Executar os testes | REQ-001 a REQ-004 | Os APKs de depuração e testes foram gerados. Os dois testes unitários passaram, incluindo a transição de estado do ViewModel. Os dois testes instrumentados passaram em cada tema, incluindo a abertura da tela e a sequência de mostrar e ocultar a explicação. |

## Comandos executados

- `gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:assembleDebugAndroidTest` — compilação e testes unitários concluídos com sucesso.
- `gradlew.bat :app:connectedDebugAndroidTest --rerun` — execução concluída com sucesso nos temas claro e escuro no emulador Pixel 4 XL com Android 14 (API 34), em modo avião.

Os relatórios locais ficam em `app/build/reports/tests/testDebugUnitTest/`
e `app/build/reports/androidTests/connected/debug/`. As capturas ficam em
`app/build/fundacao-android/claro.png` e `app/build/fundacao-android/escuro.png`.
O relatório instrumentado conserva a execução mais recente, no tema escuro.

## Verificação após a padronização de idiomas

| Requisito | Evidência |
| --- | --- |
| REQ-001 | Os valores dos recursos foram preservados. O `DemoInstrumentedTest` confirmou a abertura da tela em português nos temas claro e escuro, com o emulador API 34 em modo avião e sem rede padrão. |
| REQ-002 | O `DemoViewModelTest` e o `DemoInstrumentedTest` confirmaram que a explicação começa oculta e que dois toques exibem e ocultam o texto. O teste instrumentado iniciou a atividade real, que obtém o ViewModel pela fábrica do Hilt. |
| REQ-003 | A revisão confirmou a apresentação em `ui/demo` dentro de `:app`, com estado no ViewModel e eventos encaminhados pela tela. O namespace, o identificador do aplicativo e as dependências foram preservados. |
| REQ-004 | Os comandos acima foram repetidos. Os dois APKs foram gerados, os dois testes unitários passaram e os dois testes instrumentados passaram em cada tema. |

## Revisão

A revisão não identificou desvios dos [requisitos aprovados](requisitos.md).
Os avisos de empacotamento da biblioteca nativa e de API Java obsoleta
no Protobuf não impediram as verificações. A entrega aguarda aprovação humana.
