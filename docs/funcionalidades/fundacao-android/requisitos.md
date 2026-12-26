# Incremento 1 — Fundação Android

Estabelecer uma base Android verificável para as próximas funcionalidades.
A tela inicial é provisória e serve para verificar a inicialização do app,
a criação do ViewModel e a renderização de estado em Compose.

| Requisito | Critério de aceite | Origem |
| --- | --- | --- |
| REQ-001 | O app abre pelo lançador e exibe «Fintech Wallet» e «Ambiente de demonstração». A tela abre sem conexão e permanece legível nos temas claro e escuro. | [SPEC, §§ 1, 3, 9 e 10](../../SPEC.md) e recorte aprovado do incremento. |
| REQ-002 | O ViewModel é criado pelo Hilt e expõe estado imutável por `StateFlow`, coletado conforme o ciclo de vida. O botão «Sobre a demonstração» exibe e oculta a explicação a cada toque. Um teste unitário verifica essa transição. | [Orientações para Android](../../../AGENTS.md#android) e recorte aprovado. |
| REQ-003 | O projeto tem apenas o módulo `:app`. A interface renderiza estado e encaminha ações. As camadas de domínio e dados entram quando houver responsabilidades concretas. | [Orientações para Android](../../../AGENTS.md#android) e recorte aprovado. |
| REQ-004 | O APK de depuração e o APK instrumentado compilam. Os testes unitários passam e um teste instrumentado confirma que a tela abre e responde à ação. | [Fluxo de SDD](../../SDD.md), etapas de testes e revisão. |

Retrofit, OkHttp, Room e Navigation Compose ficam para incrementos com
requisitos de rede, persistência ou navegação. Os fluxos do MVP e o
design final seguem o [SPEC](../../SPEC.md).
