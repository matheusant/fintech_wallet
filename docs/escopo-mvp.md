# Escopo do primeiro MVP funcional

Decisão aprovada para a P-01 no [registro de pendências](PENDENCIAS.md).

- **Funcionalidades incluídas.** Cadastro, login, conta fictícia, consulta de saldo, extrato e transferências internas entre usuários fictícios do aplicativo.
- **Saldo inicial.** Cada conta recebe um saldo fictício para testes, conforme a regra em [Saldo e extrato](#saldo-e-extrato).
- **Adicionar dinheiro.** A funcionalidade fica fora do primeiro MVP. O botão não deve aparecer nessa versão.
- **Pluggy e Kobana.** As integrações ficam para incrementos posteriores. Os recursos de cada provedor serão confirmados na documentação oficial antes da definição das integrações, conforme a P-09.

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
- **Sem conexão.** Se a conexão cair enquanto o usuário já estiver na carteira, o aplicativo pode mostrar os últimos dados disponíveis, indicando que estão desatualizados e exibindo a data e a hora da última atualização. Novas transferências exigem conexão. Ao reabrir o aplicativo, o acesso à carteira exige confirmação online da [sessão](#sessão), conforme a P-03.

Os detalhes de persistência, cálculo do saldo e implementação do sorteio
ficam para o planejamento técnico.

## Destinatários e valores

Decisão aprovada para a P-05 no [registro de pendências](PENDENCIAS.md).
As regras se aplicam às transferências internas do primeiro MVP funcional.

- **Busca e identificação.** O usuário busca pelo endereço de e-mail completo cadastrado no aplicativo. Quando encontra um destinatário, o app exibe seu nome e o e-mail parcialmente mascarado para confirmação. O app não exibe uma lista pública de usuários nem permite transferências para a própria conta.
- **Valores e taxas.** O valor mínimo é R$ 0,01. O máximo é o saldo disponível no momento da validação, sem limite adicional no primeiro MVP. As transferências internas fictícias não têm taxa.
- **Validação.** A interface pode usar o saldo exibido para validar o valor. O backend faz a validação definitiva antes de efetivar a transferência.

Os controles de acesso e de tentativas na busca ficam para o planejamento
técnico, considerando o risco de revelar se uma conta existe. A atomicidade
e a idempotência das transferências continuam pendentes na P-07.
