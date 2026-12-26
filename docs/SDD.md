# Desenvolvimento orientado por especificação

Use este fluxo para entregar funcionalidades do Fintech Wallet em incrementos.
O [SPEC](SPEC.md) orienta produto e design. Os requisitos funcionais aprovados
documentam as regras de negócio e os critérios que orientam implementação e
testes. O [AGENTS.md](../AGENTS.md) define os padrões de trabalho e aprovação.

## Etapas e entregáveis

| Etapa | Entrada | Entregável |
| --- | --- | --- |
| 1. Especificação de requisitos | SPEC e objetivo da funcionalidade | Requisitos identificados, limites de escopo e critérios de aceite observáveis. |
| 2. Esclarecimento de ambiguidades | Requisitos propostos e [pendências](PENDENCIAS.md) | Respostas aprovadas e registro das questões que ainda bloqueiam a entrega. |
| 3. Planejamento técnico | Requisitos esclarecidos e estado do projeto | Plano com responsabilidades, interfaces, fluxo de dados, cenários de falha e estratégia de verificação. |
| 4. Divisão em tarefas | Plano técnico aprovado | Tarefas incrementais com requisitos associados, dependências e verificações esperadas. |
| 5. Implementação incremental | Tarefa autorizada e critérios de aceite | Alterações da tarefa e registro de desvios ou bloqueios encontrados. |
| 6. Testes | Incremento implementado e critérios de aceite | Evidências dos cenários verificados, comandos executados, resultados e lacunas. |
| 7. Code review | Alterações e evidências dos testes | Achados com evidências, impacto e referência ao requisito, ao plano ou ao teste pertinente. |
| 8. Aprovação humana | Entrega revisada e achados tratados | Decisão humana registrada. Se houver ajustes solicitados, retome a etapa pertinente mediante autorização. |

Trabalhe uma etapa por vez. Se surgir uma dúvida que altere o comportamento
aprovado, registre a pendência e esclareça-a antes de implementar o trecho afetado.

## Organização e rastreabilidade

À medida que as funcionalidades forem aprovadas, registre `requisitos.md`,
`plano.md` e `tarefas.md` em `docs/funcionalidades/<nome>/`, conforme cada
artefato for produzido. Guarde decisões de arquitetura aprovadas em
`docs/decisoes/`, com contexto, alternativas, decisão e justificativa.

Use o modelo abaixo por critério de aceite. Substitua os campos pelos links
ou pelas referências da funcionalidade.

| Requisito | Critério de aceite | Tarefa | Teste ou verificação | Revisão |
| --- | --- | --- | --- | --- |
| `REQ-###` | Comportamento observável e condições para verificá-lo | `T-###` | Cenário, referência da evidência e resultado | Achado com evidência ou registro de revisão sem achados |

## Skills do projeto

- [Refinar requisitos](../.agents/skills/refinar-requisitos/SKILL.md) apoia a especificação e o esclarecimento.
- [Planejar entrega](../.agents/skills/planejar-entrega/SKILL.md) apoia o planejamento técnico e a divisão em tarefas.
- [Revisar entrega](../.agents/skills/revisar-entrega/SKILL.md) apoia o code review e prepara o registro para aprovação humana.
