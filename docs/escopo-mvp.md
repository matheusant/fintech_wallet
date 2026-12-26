# Escopo do primeiro MVP funcional

Decisão aprovada para a P-01 no [registro de pendências](PENDENCIAS.md).

- **Funcionalidades incluídas.** Cadastro, login, conta fictícia, consulta de saldo, extrato e transferências internas entre usuários fictícios do aplicativo.
- **Saldo inicial.** Cada conta terá um saldo fictício inicial para testes. O valor e as regras detalhadas serão definidos na P-04.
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
O comportamento do saldo e do extrato sem conexão continua pendente
na P-04.
