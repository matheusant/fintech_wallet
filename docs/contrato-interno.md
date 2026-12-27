# Capacidades e princípios do contrato interno

Registro dos princípios aprovados para a P-11 no
[registro de pendências](PENDENCIAS.md). O contrato liga o aplicativo
Android ao backend FastAPI do primeiro MVP funcional.

## Capacidades necessárias

- Cadastro, login, confirmação ou restauração da [sessão](escopo-mvp.md#sessão) e logout.
- Consulta dos dados da conta fictícia e do saldo disponível.
- Consulta do extrato com filtros por período e tipo.
- Busca de destinatário pelo e-mail completo.
- Criação de transferência interna e consulta do seu resultado.
- Obtenção dos dados do [comprovante](escopo-mvp.md#status-e-comprovante) de uma transferência concluída.

O planejamento de cada funcionalidade definirá como distribuir essas
capacidades entre os endpoints.

## Princípios

- **Valores e confirmação.** Transmitir valores monetários em centavos como números inteiros. O backend é a fonte de verdade para o saldo e para a confirmação das operações.
- **Idempotência.** A criação de transferência deve aceitar uma chave de idempotência, conforme a [P-07](escopo-mvp.md#registro-de-movimentações).
- **Consulta após falha de comunicação.** O app deve conseguir consultar o resultado mesmo quando não tiver recebido o identificador da transferência. Avaliar no planejamento uma consulta autorizada pela chave de idempotência ou por outro identificador que o app já possua.
- **Erros.** Identificar os erros de forma estruturada para que o Android possa tratá-los sem depender exclusivamente do texto da mensagem.
- **Datas e horários.** Usar um formato padronizado com fuso explícito.
- **Controle de acesso.** O contrato deve prever autenticação e autorização para proteger contas, extratos, transferências e comprovantes.

## Detalhamento e revisão

Endpoints, campos, códigos HTTP, formatos concretos de erro e exemplos
serão definidos no planejamento de cada funcionalidade. O contrato aqui
tratado é exclusivamente interno. A P-11 permanece aberta até que os
contratos necessários estejam suficientemente detalhados e revisados.
