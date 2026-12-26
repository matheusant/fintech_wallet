# Pendências do MVP funcional

As seções de origem referem-se ao [SPEC v1.0](SPEC.md), que define o protótipo
e seus critérios de aceite. A coluna de decisão registra o que precisa ser
resolvido para o MVP funcional. Ao fechar uma pendência, registre a decisão
aprovada e sua referência no requisito ou no registro de arquitetura pertinente.

| ID | Área | Origem | Decisão esperada | Etapa responsável | Estado |
| --- | --- | --- | --- | --- | --- |
| P-01 | Escopo funcional | §§ 5.4, 11, 13 e 14 | Definir o recorte do primeiro MVP funcional e o papel de “Adicionar dinheiro”. | Esclarecimento de ambiguidades | Aberta |
| P-02 | Login, cadastro e perfil | §§ 4, 5.2, 5.3, 5.12, 8 e 13 | Definir campos obrigatórios, uso de CPF fictício, destino após o cadastro e alcance da recuperação de senha no MVP. | Esclarecimento de ambiguidades | Aberta |
| P-03 | Sessão | §§ 5.2, 5.12 e 8 | Definir o ciclo da sessão, incluindo expiração, restauração e saída. | Esclarecimento de ambiguidades | Aberta |
| P-04 | Saldo e extrato | §§ 5.4–5.6, 7 e 8 | Definir saldo inicial, regras de cálculo, ordenação, combinação de filtros e quais dados podem ser exibidos offline. | Esclarecimento de ambiguidades | Aberta |
| P-05 | Destinatários e valores | §§ 5.7–5.9 | Definir critérios de busca e visibilidade de destinatários, limites e taxas. | Esclarecimento de ambiguidades | Aberta |
| P-06 | Status e comprovante | §§ 5.6, 5.9–5.11, 8, 11 e 13 | Definir transições de status e disponibilidade do comprovante. O fluxo C inclui comprovante e a lista de telas obrigatórias da seção 11 o omite. | Esclarecimento de ambiguidades | Aberta |
| P-07 | Registro de movimentações | §§ 5.4–5.6, 5.8, 5.9 e 8 | Definir o modelo de movimentações e como garantir atomicidade e idempotência nas transferências. | Planejamento técnico | Aberta |
| P-08 | Persistência local | §§ 5.4 e 8 | Definir o que o Room pode armazenar e como atualizar e limpar os dados locais, conforme o comportamento offline aprovado. | Planejamento técnico | Aberta |
| P-09 | Pluggy e Kobana | §§ 1, 5.6, 5.7, 8 e 10. Provedores indicados na solicitação do projeto. | Confirmar na documentação oficial o papel de cada provedor, as operações disponíveis em sandbox e como acompanhar seus resultados. Definir em qual incremento entra cada integração confirmada. | Planejamento técnico | Aberta |
| P-10 | Banco do backend | §§ 5.4–5.6, 5.8 e 5.9. Escolha delegada ao planejamento técnico na solicitação do projeto. | Registrar a escolha do banco, considerando transações e concorrência entre débitos. | Planejamento técnico | Aberta |
| P-11 | Contrato interno | §§ 5.2, 5.4–5.10 e 8. FastAPI indicado na solicitação do projeto. | Definir o contrato entre Android e FastAPI após a aprovação das regras de negócio. | Planejamento técnico | Aberta |
