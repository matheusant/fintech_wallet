# Fintech Wallet

O Fintech Wallet é um projeto Android de portfólio em fase inicial de
desenvolvimento. O objetivo é explorar como uma carteira digital pode
apresentar saldos, histórico de transações e transferências com clareza.
O repositório contém a base do aplicativo Android, a especificação do
produto e o fluxo de desenvolvimento.

## Escopo planejado

- Cadastro de conta e acesso à carteira
- Consulta de saldo, histórico e detalhes das transações
- Transferências internas entre contas fictícias, com revisão dos dados
  e acompanhamento da situação da operação
- Simulação de operações externas em ambientes sandbox

Todas as contas e transações são demonstrativas. O projeto usará dados
fictícios e nunca movimentará dinheiro real.

## Tecnologias e arquitetura

| Área | Configurado hoje | Planejado |
| --- | --- | --- |
| Android | Kotlin, Gradle, Jetpack Compose e Material 3 | MVVM, Clean Architecture, Hilt, Retrofit, OkHttp, Coroutines, Flow, StateFlow, Room e Navigation Compose |
| Backend | — | Python e FastAPI. O banco de dados ainda será definido. |
| Integrações externas | — | Pluggy e Kobana em ambiente sandbox. Os recursos disponíveis serão confirmados na documentação oficial de cada provedor. |

O aplicativo Android usará MVVM e Clean Architecture para separar
apresentação, regras de domínio e acesso a dados. O backend manterá
as rotas e os esquemas HTTP separados das regras de negócio, da
persistência e das integrações com provedores. O backend validará
as operações financeiras e confirmará sua situação.

## Fluxo de desenvolvimento

O projeto segue o desenvolvimento orientado por especificação
(Spec-Driven Development, SDD). O trabalho passa pela especificação
de requisitos, pelo esclarecimento de ambiguidades, pelo planejamento
técnico, pela divisão em tarefas, pela implementação incremental,
pelos testes, pela revisão de código e pela aprovação humana.

- [Especificação do produto e da interface](docs/SPEC.md)
- [Fluxo de desenvolvimento orientado por especificação](docs/SDD.md)
- [Decisões pendentes](docs/PENDENCIAS.md)
- [Orientações para agentes](AGENTS.md)

O trabalho começa em uma branch `feature/*` criada a partir de `develop`.
As mudanças voltam para `develop` por meio de pull requests. As versões
revisadas são integradas de `develop` para `main`. Os commits seguem a
convenção Conventional Commits, com descrições em português do Brasil.
Um exemplo é `docs(readme): descrever a arquitetura planejada da carteira`.
