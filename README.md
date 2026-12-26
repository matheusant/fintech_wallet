# Fintech Wallet

Fintech Wallet is an Android portfolio project in early development. It explores
how a digital wallet can make balances, transaction history, and transfers easy
to understand. The repository currently contains the Android starter project,
the product specification, and the development workflow.

## Planned scope

- Account registration and sign-in
- Wallet balance, transaction history, and transaction details
- Internal transfers between fictional accounts, with review and status tracking
- Simulated external operations in sandbox environments

All accounts and transactions are for demonstration. The project will use
fictional data and will never move real money.

## Technology and architecture

| Area | Configured today | Planned |
| --- | --- | --- |
| Android | Kotlin, Gradle, Jetpack Compose, and Material 3 | MVVM, Clean Architecture, Hilt, Retrofit, OkHttp, Coroutines, Flow, StateFlow, Room, and Navigation Compose |
| Backend | — | Python and FastAPI. The database is still to be selected. |
| External integrations | — | Pluggy and Kobana are planned sandbox integrations. Supported capabilities will be confirmed against each provider’s official documentation. |

The Android app will use MVVM and Clean Architecture to separate presentation,
domain rules, and data access. The backend will separate HTTP routes and schemas
from business rules, persistence, and provider integrations. The backend will
validate financial operations and confirm their status.

## Development workflow

The project follows Spec-Driven Development (SDD). Work moves from requirements
and clarification through technical planning, task breakdown, incremental
implementation, testing, code review, and human approval.

- [Product and UI specification](docs/SPEC.md)
- [Spec-Driven Development workflow](docs/SDD.md)
- [Open decisions](docs/PENDENCIAS.md)
- [Agent guidelines](AGENTS.md)

Work starts on a `feature/*` branch created from `develop`. Feature branches
return to `develop` through pull requests, and reviewed releases move from
`develop` to `main`. Commits follow Conventional Commits, for example
`docs(readme): describe the planned wallet architecture`.
