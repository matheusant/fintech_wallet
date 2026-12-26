# Fintech Wallet

## Fluxo de trabalho

1. Especifique o requisito e seus critérios de aceite.
2. Esclareça ambiguidades e registre as decisões aprovadas.
3. Planeje a solução técnica.
4. Divida o plano em tarefas incrementais e verificáveis.
5. Implemente a tarefa autorizada.
6. Execute os testes pertinentes e registre os resultados.
7. Faça o code review contra o requisito, o plano e os testes.
8. Submeta a entrega à aprovação humana.

Trabalhe na etapa autorizada. Antes de criar ou modificar arquivos,
obtenha aprovação para o conjunto de mudanças. Alterações em Gradle ou
dependências exigem aprovação explícita.

## Idioma e controle de versão

Escreva em português do Brasil o README, a documentação de configuração e
desenvolvimento, as explicações sobre decisões técnicas e todos os textos
visíveis ao usuário, incluindo os valores dos recursos de texto da interface.

Use inglês nos identificadores técnicos, incluindo nomes de classes,
interfaces, funções, métodos, propriedades, variáveis, pacotes, arquivos de
código, testes e recursos.

Siga Conventional Commits no formato `tipo(escopo): descrição`, com escopo
opcional. Escreva a descrição e o corpo da mensagem em português do Brasil.
Mantenha os tipos padronizados em inglês (`feat`, `fix`, `docs`, `chore`,
`test`, `refactor`, `ci` e `build`).

### Exemplos

- `feat(statement): adicionar filtro por período`
- `fix(session): tratar autenticação expirada`
- `docs(readme): traduzir a apresentação do projeto`
- `chore(repo): organizar regras de exclusão`
- `test(transfer): cobrir tentativa de envio duplicado`

Obtenha autorização explícita do responsável pelo projeto antes de
executar qualquer commit ou push.

## Requisitos e rastreabilidade

Use o [SPEC](docs/SPEC.md) como referência de produto e design. Consulte
o [registro de pendências](docs/PENDENCIAS.md) para identificar questões
abertas e o [fluxo de SDD](docs/SDD.md) para organizar a entrega. Vincule
cada tarefa e verificação ao requisito aprovado. Registre decisões de
arquitetura com contexto, alternativas e justificativa. Resolva conflitos
de escopo antes de implementar.

## Android

Use Kotlin e Jetpack Compose com MVVM e Clean Architecture. Mantenha
a apresentação dependente do domínio e as implementações de dados atrás
das interfaces do domínio. Mantenha regras de negócio fora dos composables.
Exponha estado imutável por StateFlow no ViewModel e colete-o conforme
o ciclo de vida. Use Hilt para injeção, Retrofit e OkHttp para HTTP,
Coroutines e Flow para operações assíncronas, Room para persistência
local e Navigation Compose para navegação.

## Backend e operações financeiras

Use Python e FastAPI. Separe rotas e schemas HTTP das regras de negócio,
da persistência e das integrações com provedores. Revalide as operações
no servidor e represente dinheiro com precisão exata. Planeje
atomicidade e idempotência para transferências. Após uma resposta
incerta, consulte o status antes de permitir nova submissão.

Restrinja Pluggy e Kobana ao sandbox. Confirme endpoints, campos,
autenticação e estados em documentação oficial antes de propor contratos
ou adaptar respostas. Use dados fictícios, mascare identificadores e
mantenha credenciais de provedores no backend, fora do código e dos logs.

## Verificação e aprovação

Teste os critérios de aceite e os cenários de falha aplicáveis. Registre
os comandos executados, os resultados e as verificações pendentes. O code
review deve conferir o escopo, os riscos de regressão e, quando aplicável,
sessão, saldo, duplicidade, confirmação de status e acessibilidade.
Encaminhe a entrega revisada para aprovação humana.
