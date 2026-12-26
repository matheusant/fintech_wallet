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

As regras de sessão, incluindo expiração, restauração e logout, continuam
pendentes na P-03.
