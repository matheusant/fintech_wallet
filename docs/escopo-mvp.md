# Escopo do primeiro MVP funcional

Decisão aprovada para a P-01 no [registro de pendências](PENDENCIAS.md).

- **Funcionalidades incluídas.** Cadastro, login, conta fictícia, consulta de saldo, extrato e transferências internas entre usuários fictícios do aplicativo.
- **Saldo inicial.** Cada conta recebe um saldo fictício para testes, conforme a regra em [Saldo e extrato](#saldo-e-extrato).
- **Adicionar dinheiro.** A funcionalidade fica fora do primeiro MVP. O botão não deve aparecer nessa versão.
- **Pluggy e Kobana.** As integrações ficam para incrementos posteriores, na ordem descrita em [Integrações sandbox](#integrações-sandbox).

## Cadastro e login

Decisão aprovada para a P-02 no [registro de pendências](PENDENCIAS.md).

- O cadastro solicita nome completo, e-mail e senha. O login utiliza e-mail e senha.
- Após um cadastro bem-sucedido, o usuário é autenticado e direcionado à tela inicial da carteira.
- O cadastro não solicita CPF. As contas são fictícias e ainda não há uma regra que justifique a coleta.
- A recuperação de senha fica fora do primeiro MVP. A interface omite a opção “Esqueci minha senha”.

A ausência do CPF e da recuperação de senha altera o recorte do MVP funcional
em relação ao [protótipo original](SPEC.md), que prevê CPF no cadastro (§ 5.3)
e o link “Esqueci minha senha” no login (§ 5.2).

O comportamento após a autenticação está descrito em [Sessão](#sessão).

## Sessão

Decisão aprovada para a P-03 no [registro de pendências](PENDENCIAS.md).

- Após login ou cadastro bem-sucedido, o aplicativo abre a carteira e preserva a sessão no dispositivo.
- Ao reabrir, o aplicativo tenta restaurar a sessão e exige conexão para confirmá-la. Se a sessão for válida, abre a carteira sem solicitar novo login. Se estiver expirada ou tiver sido revogada, direciona o usuário ao login.
- Se faltar conexão ou ocorrer uma falha de comunicação durante a confirmação, o aplicativo informa o problema e oferece a opção “Tentar novamente”. Uma falha de rede não é tratada como sessão expirada.
- Ao sair da conta, o aplicativo encerra a sessão, remove as credenciais e os dados locais associados à conta e retorna à tela de login.

A implementação, o armazenamento e a renovação da sessão, os tipos de
token e os tempos de expiração ficam para o planejamento técnico.
O comportamento do saldo e do extrato sem conexão está descrito em
[Saldo e extrato](#saldo-e-extrato).

## Saldo e extrato

Decisão aprovada para a P-04 no [registro de pendências](PENDENCIAS.md).

- **Saldo inicial.** Ao criar cada conta, o backend sorteia um saldo fictício entre R\$ 1.000,00 e R\$ 10.000,00, incluindo os limites. Cada conta tem seu próprio sorteio e contas diferentes podem receber valores iguais. O crédito aparece no extrato como “Saldo inicial demonstrativo”.
- **Saldo confirmado.** O backend calcula e confirma o saldo. Créditos confirmados aumentam o saldo e débitos confirmados o diminuem.
- **Extrato.** O extrato mostra as movimentações mais recentes primeiro. O usuário pode combinar o filtro de período com o de tipo, que oferece “Todas”, “Entradas” e “Saídas”.
- **Sem conexão.** Se a conexão cair enquanto o usuário já estiver na carteira, o aplicativo pode mostrar os últimos dados disponíveis, indicando possível desatualização e exibindo a data e a hora da última atualização bem-sucedida. Novas transferências exigem conexão. Ao reabrir o aplicativo, o acesso à carteira exige confirmação online da [sessão](#sessão), conforme a P-03. As regras de consulta e atualização do cache estão em [Persistência local](#persistência-local).

Os detalhes de persistência, cálculo do saldo e implementação do sorteio
ficam para o planejamento técnico.

## Destinatários e valores

Decisão aprovada para a P-05 no [registro de pendências](PENDENCIAS.md).
As regras se aplicam às transferências internas do primeiro MVP funcional.

- **Busca e identificação.** O usuário busca pelo endereço de e-mail completo cadastrado no aplicativo. Quando encontra um destinatário, o app exibe seu nome e o e-mail parcialmente mascarado para confirmação. O app não exibe uma lista pública de usuários nem permite transferências para a própria conta.
- **Valores e taxas.** O valor mínimo é R$ 0,01. O máximo é o saldo disponível no momento da validação, sem limite adicional no primeiro MVP. As transferências internas fictícias não têm taxa.
- **Validação.** A interface pode usar o saldo exibido para validar o valor. O backend faz a validação definitiva antes de efetivar a transferência.

Os controles de acesso e de tentativas na busca ficam para o planejamento
técnico, considerando o risco de revelar se uma conta existe. As garantias de
atomicidade e idempotência estão em [Registro de movimentações](#registro-de-movimentações).

## Status e comprovante

Decisão aprovada para a P-06 no [registro de pendências](PENDENCIAS.md).
As regras se aplicam às transferências internas do primeiro MVP funcional.

- **Status.** A transferência pode estar “Pendente”, “Concluída” ou “Rejeitada”. Uma transferência pendente pode passar para concluída ou rejeitada. Se o processamento for imediato, a primeira resposta pode indicar um desses dois resultados. O app só exibe “Concluída” depois que o backend confirma a transferência e o registro das movimentações. “Rejeitada” indica que o backend recusou a operação, por exemplo, por saldo insuficiente.
- **Resultado desconhecido.** Se uma falha de comunicação após o envio impedir a confirmação, o app exibe “Não foi possível confirmar o resultado” e consulta o status antes de permitir uma nova tentativa. Essa é uma condição observada pelo app e não exige, por si só, um status persistido da transferência.
- **Comprovante.** Disponível somente para transferências concluídas, exibe valor, destinatário, data, identificador e status. Pode ser aberto pela tela de resultado ou pelo detalhe da movimentação no extrato. No primeiro MVP, o comprovante é exibido dentro do app. Compartilhamento e geração de PDF ficam para uma etapa posterior.

A decisão esclarece a diferença entre o fluxo C da seção 13 do
[SPEC](SPEC.md), que inclui o comprovante, e a lista original de telas
obrigatórias da seção 11, que o omite. O comprovante faz parte do fluxo de
sucesso do primeiro MVP funcional.

Os detalhes de persistência, implementação das transições e consulta de
status ficam para o planejamento técnico. As garantias de atomicidade
e idempotência estão em [Registro de movimentações](#registro-de-movimentações).

## Registro de movimentações

Decisão aprovada para a P-07 no [registro de pendências](PENDENCIAS.md).
As regras se aplicam às transferências internas do primeiro MVP funcional.

- **Registro.** Cada transferência tem um identificador que permite consultar seu status e relacioná-la às movimentações das contas de origem e destino. Uma transferência concluída gera um débito na origem e um crédito no destino, visíveis nos respectivos extratos.
- **Atomicidade.** O débito, o crédito, os registros das movimentações e a conclusão da transferência são confirmados em conjunto. Uma falha não pode deixar o débito confirmado sem o crédito correspondente nem o crédito confirmado sem o débito.
- **Idempotência.** Cada intenção de transferência usa uma chave de idempotência. Ao receber a mesma solicitação com a mesma chave, o backend retorna o resultado ou o estado já associado, sem criar outra transferência nem repetir o débito e o crédito. O backend rejeita a reutilização da chave com dados diferentes. Uma nova transferência intencional usa uma nova chave. Se o resultado for desconhecido, o app consulta o status antes de permitir nova tentativa, conforme [Status e comprovante](#status-e-comprovante).
- **Concorrência.** O backend protege o saldo contra transferências concorrentes. Com saldo de R\$ 100,00 e duas solicitações de R\$ 80,00, no máximo uma pode ser concluída.
- **Rejeições.** A tentativa fica registrada para consulta de status e aparece no extrato como “Rejeitada”, sem gerar débito, crédito ou alteração de saldo.

A [P-10 aprova PostgreSQL como banco do backend](decisoes/p-10-postgresql.md).
Os mecanismos de transação e controle de concorrência ficam para o
planejamento técnico. A [P-11 registra os princípios do contrato interno](contrato-interno.md),
que será detalhado e revisado no planejamento de cada funcionalidade.

## Persistência local

Decisão aprovada para a P-08 no [registro de pendências](PENDENCIAS.md).

- **Cache de leitura.** O Room guarda os últimos dados de [saldo e extrato](#saldo-e-extrato) recebidos do backend para a conta autenticada, com a data e a hora da última atualização bem-sucedida. O backend confirma o saldo e as transferências. Uma consulta bem-sucedida atualiza os dados locais. Após uma transferência confirmada, o app busca o saldo e o extrato atualizados.
- **Queda de conexão.** Se a carteira já estiver aberta com sessão confirmada, o app pode exibir os últimos dados disponíveis, com aviso de possível desatualização e a data e a hora da última atualização bem-sucedida. Se não houver dados locais, o app informa que ainda não há dados disponíveis offline. Nesse caso, não inventa um saldo nem apresenta um extrato vazio como se tivesse sido confirmado pelo backend.
- **Atualização com a carteira aberta.** Quando a conexão voltar, o app tenta atualizar saldo e extrato automaticamente. Ao abrir ou retomar a carteira com conexão, pode verificar se os dados precisam de atualização. Se a atualização falhar, mantém os últimos dados disponíveis com o aviso de desatualização e oferece a opção de tentar novamente manualmente. A sincronização em segundo plano com WorkManager fica fora do primeiro MVP.
- **Sessão e transferências.** Ao reabrir o app, o acesso à carteira exige confirmação online da [sessão](#sessão). Ao sair da conta, o app remove os dados locais associados ao usuário, conforme a P-03. O app não cria nem enfileira transferências offline. Nas transferências online, o backend faz a validação definitiva do saldo.

A estrutura das tabelas, a observação da conectividade, o fluxo de
atualização e a separação dos dados por conta ficam para o planejamento
técnico.

## Integrações sandbox

Decisão aprovada para a P-09 no [registro de pendências](PENDENCIAS.md).

### Ordem dos incrementos

1. Concluir o primeiro MVP da carteira fictícia com transferências internas, conforme a P-01.
2. Em um incremento posterior, integrar a Pluggy para consultar contas, saldos e movimentações de uma instituição simulada em sandbox, após confirmar o suporte a essas consultas.
3. Em outro incremento posterior, integrar a Kobana para simular uma transferência Pix externa em sandbox e acompanhar seu resultado, após confirmar o suporte à operação.

### Separação dos ambientes

- O backend do Fintech Wallet controla a carteira fictícia própria e suas transferências internas.
- Os dados consultados pela Pluggy representam uma conta externa simulada.
- As operações realizadas na Kobana representam operações externas no sandbox da Kobana.

Qualquer atualização de saldos ou operações entre esses ambientes dependerá
de uma regra de negócio e de uma integração definidas posteriormente.

### Acompanhamento e validação

A proposta para a Kobana é registrar o identificador retornado pelo provedor
e acompanhar o resultado por consulta de status e, quando aplicável, webhook.

No início do incremento de cada provedor, reconfirmar suas capacidades e
condições de acesso na documentação oficial. Antes da implementação,
confirmar na documentação os estados, a autenticação, a validação dos
eventos, os requisitos de conta e a operação específica, conforme aplicável,
e verificar o comportamento no sandbox.

Todas as operações externas do projeto permanecem em sandbox e usam dados
fictícios.
