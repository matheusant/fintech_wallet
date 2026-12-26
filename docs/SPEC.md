# Fintech Wallet --- Product & UI Specification

**Documento:** SPEC.md\
**Versão:** 1.0\
**Plataforma:** Android nativo\
**Objetivo:** orientar a criação dos layouts e protótipos no Figma.

------------------------------------------------------------------------

## 1. Visão do produto

Fintech Wallet é um aplicativo Android de carteira digital desenvolvido
como projeto de portfólio. A experiência deve transmitir segurança,
clareza e simplicidade, semelhante à de um aplicativo financeiro
moderno.

O aplicativo permitirá que usuários:

-   Visualizem saldo e resumo financeiro.
-   Consultem extrato e detalhes de movimentações.
-   Realizem transferências entre contas fictícias dentro da plataforma.
-   Simulem operações de pagamento por uma integração externa em
    ambiente sandbox.
-   Acompanhem o status de operações e consultem seu histórico.

**Importante:** o produto inicial é um ambiente demonstrativo. Nenhuma
tela deve sugerir que dinheiro real está sendo movimentado. Operações
externas serão realizadas somente em sandbox, quando a integração
estiver implementada.

## 2. Público e princípios de experiência

### Público principal

Pessoas que utilizam aplicativos bancários e carteiras digitais e
precisam realizar consultas e transferências de forma rápida e
compreensível.

### Princípios de UX

1.  **Confiança:** valores, destinatários e status devem ser explícitos.
2.  **Transparência:** apresentar taxas, dados do destinatário e resumo
    antes da confirmação.
3.  **Prevenção de erros:** confirmação clara antes de efetivar uma
    transferência.
4.  **Feedback:** toda ação deve apresentar carregamento, sucesso ou
    erro.
5.  **Consistência:** padrões visuais e de navegação devem ser iguais em
    todas as telas.
6.  **Acessibilidade:** contraste adequado, textos legíveis e alvos de
    toque confortáveis.

## 3. Direção visual

### Conceito

Interface contemporânea, minimalista e confiável. Evitar excesso de
gradientes, efeitos decorativos, gráficos sem função ou aparência
excessivamente semelhante a uma marca bancária existente.

### Paleta sugerida

  Token            Cor         Uso
  ---------------- ----------- --------------------------------------------
  Primary          `#2457D6`   Ações principais, links e elementos ativos
  Primary Dark     `#173D9B`   Estados pressionados e ênfase
  Background       `#F6F8FC`   Fundo principal claro
  Surface          `#FFFFFF`   Cards, campos e folhas
  Text Primary     `#172033`   Títulos e conteúdo principal
  Text Secondary   `#667085`   Legendas e metadados
  Success          `#16865A`   Transferência concluída
  Warning          `#B7791F`   Operação pendente ou atenção
  Error            `#C93636`   Falha, rejeição e validação
  Divider          `#E6EAF0`   Separadores e bordas

A paleta é uma proposta inicial. Criar também variantes para dark mode,
mantendo contraste e sem depender apenas da cor para comunicar estados.

### Tipografia

-   Usar uma família sem serifa de alta legibilidade, preferencialmente
    **Roboto** ou **Inter**.
-   Título principal: 24--28 sp, semibold.
-   Título de seção: 18--20 sp, semibold.
-   Texto padrão: 14--16 sp.
-   Legendas: mínimo recomendado de 12 sp.
-   Valores monetários em destaque: 28--32 sp, semibold.
-   Usar números tabulares quando disponíveis para alinhar valores.

### Espaçamento e forma

-   Base de espaçamento: múltiplos de 4 dp.
-   Margem horizontal padrão: 20 dp.
-   Espaçamento entre seções: 24 dp.
-   Cards: raio de 16 dp.
-   Campos e botões: raio de 12 dp.
-   Botão principal: altura mínima de 52 dp.
-   Alvo de toque: pelo menos 48 × 48 dp.
-   Ícones: traço simples e consistente.

### Layout

-   Projetar primeiro para Android em 360 × 800 dp.
-   Criar variações para telas compactas e maiores.
-   Considerar status bar, navigation bar, teclado e áreas seguras.
-   Evitar fixar conteúdo importante atrás de barras do sistema.
-   Formulários devem permanecer utilizáveis com o teclado aberto.

## 4. Arquitetura de navegação

Usar uma barra de navegação inferior nas áreas principais, com quatro
destinos:

1.  **Início** --- dashboard e saldo.
2.  **Extrato** --- lista e filtros de transações.
3.  **Transferir** --- início do fluxo de transferência.
4.  **Perfil** --- dados e configurações da conta.

O fluxo de autenticação fica fora da navegação principal.

### Mapa de telas

``` text
Splash
  └── Login
       ├── Cadastro
       └── Início
            ├── Extrato
            │    └── Detalhe da transação
            ├── Transferir
            │    ├── Selecionar destinatário
            │    ├── Informar valor
            │    ├── Revisar transferência
            │    ├── Resultado
            │    └── Comprovante / detalhe
            └── Perfil
                 ├── Dados pessoais
                 └── Segurança e configurações
```

## 5. Telas e requisitos

### 5.1 Splash

**Objetivo:** apresentar a identidade do produto durante a
inicialização.

Elementos: - Logotipo/ícone Fintech Wallet. - Nome do aplicativo. -
Fundo na cor primária ou superfície clara. - Indicador de carregamento
somente se a inicialização demorar.

Não exibir informações financeiras nesta tela.

### 5.2 Login

**Objetivo:** permitir que um usuário existente acesse a carteira.

Elementos: - Logotipo e saudação curta. - Campo de e-mail. - Campo de
senha com opção de mostrar/ocultar. - Botão principal "Entrar". - Link
"Esqueci minha senha". - Link "Criar conta". - Área para mensagem de
erro.

Estados: - Inicial. - Campos inválidos. - Enviando. - Credenciais
incorretas. - Falha de conexão. - Sucesso e navegação para Início.

### 5.3 Cadastro

**Objetivo:** criar uma conta demonstrativa.

Campos: - Nome completo. - E-mail. - CPF (máscara visual; validação real
será feita no backend se exigida). - Senha. - Confirmar senha. -
Checkbox de aceite dos termos, com link para leitura.

Elementos: - Botão "Criar conta". - Link "Já tenho uma conta". -
Mensagens de validação próximas aos campos.

Não solicitar dados de cartão ou credenciais bancárias.

### 5.4 Início / Dashboard

**Objetivo:** apresentar rapidamente a situação da carteira e os atalhos
principais.

Hierarquia sugerida:

1.  Cabeçalho com saudação e avatar.
2.  Card de saldo total.
3.  Ação para ocultar/exibir saldo.
4.  Atalhos: "Transferir", "Adicionar dinheiro" (pode aparecer
    desabilitado ou como funcionalidade futura) e "Ver extrato".
5.  Seção "Últimas movimentações".
6.  Link "Ver todas".
7.  Navegação inferior.

Card de saldo: - Label "Saldo disponível". - Valor em BRL, por exemplo
`R$ 2.450,90`. - Ícone de visibilidade. - Opcional: informação discreta
de atualização.

Movimentações: - Ícone conforme tipo. - Descrição ou nome da
contraparte. - Data e horário. - Valor com sinal positivo/negativo. -
Status quando relevante.

Estados: - Carregando com skeleton. - Saldo disponível. - Saldo
oculto. - Carteira sem movimentações. - Erro ao carregar com ação
"Tentar novamente". - Sem conexão, indicando se os dados exibidos são
locais e quando foram atualizados.

### 5.5 Extrato

**Objetivo:** consultar movimentações de forma organizada.

Elementos: - Título "Extrato". - Saldo atual em versão compacta,
opcional. - Campo de busca por nome ou descrição. - Filtros por período
e tipo. - Lista agrupada por data: "Hoje", "Ontem" ou data completa. -
Cada item mostra descrição, contraparte, horário e valor. - Indicador
visual e textual de status.

Filtros: - Todas. - Entradas. - Saídas. - Pendentes. - Concluídas. -
Rejeitadas.

Estados: - Lista carregando. - Lista preenchida. - Nenhuma
movimentação. - Nenhum resultado para o filtro. - Erro de rede. -
Paginação/carregamento de mais itens.

### 5.6 Detalhe da transação

**Objetivo:** apresentar informações completas e inequívocas de uma
movimentação.

Elementos: - Ícone e status textual. - Valor em destaque. - Tipo:
transferência recebida, enviada ou pagamento. - Nome e identificador
mascarado da contraparte. - Data e horário. - Identificador da
transação. - Descrição, se houver. - Origem/destino. - Taxa, somente se
aplicável. - Botão "Compartilhar comprovante", se houver comprovante
disponível.

Status possíveis: - Pendente. - Processando. - Concluída. - Rejeitada. -
Cancelada.

Não mostrar uma transação como concluída antes da confirmação do
backend/provedor.

### 5.7 Transferência --- selecionar destinatário

**Objetivo:** identificar para quem o usuário deseja transferir.

Para transferência interna: - Campo para buscar por e-mail,
identificador ou chave demonstrativa. - Lista de destinatários fictícios
recentes ou encontrados. - Avatar ou iniciais. - Nome. - Identificador
parcialmente mascarado.

Para pagamento externo sandbox: - Separar visualmente o fluxo de
pagamento externo. - Exibir somente os campos exigidos pelo provedor
integrado. - Não reutilizar dados reais de pessoas em protótipos.

Estados: - Busca vazia. - Buscando. - Destinatário encontrado. - Nenhum
destinatário. - Erro de consulta.

### 5.8 Transferência --- informar valor

**Objetivo:** definir o valor e a descrição da transferência.

Elementos: - Nome e identificador do destinatário selecionado. - Campo
numérico de valor em BRL. - Sugestões rápidas de valor são opcionais. -
Campo opcional de descrição/mensagem. - Saldo disponível. - Botão
"Continuar".

Validações visuais: - Valor vazio. - Valor igual a zero ou negativo. -
Valor acima do saldo disponível. - Limite de transferência excedido, se
houver regra. - Destinatário inválido.

O backend deve validar novamente todas as regras. A validação da
interface não é uma barreira de segurança.

### 5.9 Transferência --- revisão e confirmação

**Objetivo:** permitir que o usuário confira os dados antes de enviar.

Elementos: - Título "Confirmar transferência". - Destinatário e
identificador mascarado. - Valor. - Descrição. - Taxa, se aplicável. -
Total debitado. - Saldo estimado após a operação. - Aviso de que a
operação será processada. - Botão principal "Confirmar transferência". -
Ação secundária "Voltar e editar".

Durante o envio: - Desabilitar novas submissões. - Exibir indicador de
processamento. - Evitar que toques repetidos criem operações
duplicadas. - Não afirmar sucesso antes da confirmação do servidor.

### 5.10 Resultado da transferência

Criar variações visuais para:

**Concluída** - Ícone de sucesso. - Texto "Transferência concluída". -
Valor e destinatário. - Data e horário. - Ações "Ver comprovante" e
"Voltar ao início".

**Pendente** - Ícone de relógio. - Texto "Transferência em
processamento". - Explicação de que o status será atualizado. - Ação
"Acompanhar transferência".

**Rejeitada ou com falha** - Ícone de erro. - Texto claro, sem linguagem
técnica. - Motivo amigável quando fornecido com segurança pelo
backend. - Ação para tentar novamente, somente quando a operação puder
ser repetida com segurança.

### 5.11 Comprovante

**Objetivo:** apresentar um resumo compartilhável da operação.

Elementos: - Marca Fintech Wallet. - Status. - Valor. - Origem e
destino. - Data e horário. - Identificador da transação. - Botão
"Compartilhar".

Usar dados fictícios nos protótipos. Mascarar identificadores pessoais.

### 5.12 Perfil e configurações

Elementos: - Avatar/iniciais. - Nome e e-mail. - Identificador da conta
mascarado. - Acesso a dados pessoais. - Segurança. - Preferências de
notificações. - Termos e privacidade. - Versão do aplicativo. - Sair da
conta.

Não desenhar recursos de biometria ou recuperação de senha como
funcionais antes de serem implementados.

## 6. Componentes reutilizáveis

Criar componentes no Figma com variantes e estados:

-   `PrimaryButton`: padrão, pressionado, desabilitado, carregando.
-   `SecondaryButton`.
-   `TextField`: padrão, foco, erro, preenchido, desabilitado.
-   `BalanceCard`: saldo visível e oculto.
-   `TransactionItem`: entrada, saída, pendente, concluída e rejeitada.
-   `StatusChip`: pendente, processando, concluída, rejeitada e
    cancelada.
-   `BottomNavigation`: quatro destinos e estado selecionado.
-   `Avatar`: imagem, iniciais e fallback.
-   `EmptyState`: ícone, título, descrição e ação opcional.
-   `ErrorState`: mensagem e botão de tentar novamente.
-   `LoadingSkeleton`.
-   `ConfirmationSummary`.
-   `FilterChip`.
-   `SectionHeader`.

Componentes devem usar Auto Layout, propriedades claras e variantes.
Evitar duplicar componentes com pequenas diferenças de estilo.

## 7. Conteúdo demonstrativo

Utilizar dados inteiramente fictícios no Figma.

Usuário: - Nome: Alex Martins. - E-mail: alex.martins@example.com. -
Identificador: `***.***.***-42`.

Carteira: - Saldo disponível: R\$ 2.450,90.

Movimentações de exemplo:

  Descrição         Tipo                   Valor Status
  ----------------- -------------- ------------- -----------
  Mercado Central   Pagamento        -R\$ 156,80 Concluída
  Marina Costa      Pix recebido     +R\$ 320,00 Concluída
  João Ribeiro      Pix enviado       -R\$ 75,00 Concluída
  Loja Exemplo      Pagamento         -R\$ 89,90 Pendente
  Reembolso Loja    Estorno           +R\$ 42,50 Concluída

Os valores são apenas conteúdo de protótipo; não representam uma regra
de cálculo ou saldo conciliado.

## 8. Estados globais e feedback

Toda tela que depende de dados remotos deve prever:

-   Loading.
-   Conteúdo.
-   Conteúdo vazio.
-   Erro recuperável.
-   Falha de autenticação/sessão expirada, quando aplicável.
-   Sem conexão.
-   Atualização em andamento.

Mensagens devem explicar o que aconteceu e, quando possível, o próximo
passo. Evitar mensagens genéricas como "Erro desconhecido".

Para operações financeiras, distinguir claramente: - Solicitação ainda
não enviada. - Solicitação enviada e aguardando confirmação. - Operação
concluída. - Operação rejeitada. - Resultado desconhecido por falha de
comunicação.

Se o resultado for desconhecido, orientar o usuário a consultar o status
antes de tentar novamente.

## 9. Acessibilidade

-   Contraste compatível com WCAG AA sempre que possível.
-   Não usar somente verde/vermelho para indicar status; incluir texto e
    ícone.
-   Descrever ícones funcionais para leitores de tela.
-   Campos com rótulos persistentes, não apenas placeholder.
-   Ordem de foco coerente.
-   Textos escaláveis sem cortes.
-   Alvos de toque mínimos de 48 dp.
-   Respeitar preferências de tamanho de fonte e redução de animação.
-   Máscaras e valores devem ser anunciados de forma compreensível.

## 10. Segurança e confiança na interface

-   Não solicitar senha bancária de outras instituições.
-   Não exibir tokens, chaves de API ou dados técnicos.
-   Mascarar CPF, e-mail, telefone e identificadores.
-   Confirmar destinatário e valor antes da transferência.
-   Mostrar claramente quando uma operação está em sandbox/demonstração.
-   Nunca prometer que uma transação foi concluída antes da confirmação
    do servidor.
-   Em ambiente demonstrativo, incluir indicação discreta como "Ambiente
    de demonstração" em áreas apropriadas.

## 11. Escopo: primeira versão (MVP)

### Obrigatório no protótipo Figma

1.  Login.
2.  Cadastro.
3.  Dashboard.
4.  Extrato.
5.  Detalhe da transação.
6.  Seleção de destinatário.
7.  Inserção de valor.
8.  Revisão e confirmação.
9.  Resultado concluído.
10. Resultado pendente.
11. Resultado com falha.
12. Perfil.

### Fora do MVP visual

-   Investimentos.
-   Cartão físico ou virtual.
-   Empréstimos.
-   Open Finance completo.
-   Pagamentos reais.
-   Notificações push reais.
-   Biometria funcional.
-   Gestão de limites complexos.

Esses itens podem ser adicionados em versões futuras, caso tenham
justificativa de produto.

## 12. Organização sugerida no Figma

Criar páginas:

1.  `00 — Cover`
2.  `01 — Foundations` (cores, tipografia, grid, espaçamento e ícones)
3.  `02 — Components`
4.  `03 — Authentication`
5.  `04 — Home`
6.  `05 — Transactions`
7.  `06 — Transfers`
8.  `07 — Profile`
9.  `08 — Prototype Flows`

Nomear frames com padrão consistente, por exemplo: - `Login / Default` -
`Home / Loaded` - `Home / Loading` - `Statement / Empty` -
`Transfer / Review` - `Transfer Result / Success` -
`Transfer Result / Pending` - `Transfer Result / Failure`

## 13. Fluxos que devem ser prototipados

### Fluxo A --- Primeiro acesso

Splash → Login → Cadastro → Dashboard.

### Fluxo B --- Consultar movimentação

Dashboard → Extrato → Detalhe da transação.

### Fluxo C --- Transferência interna bem-sucedida

Dashboard → Transferir → Selecionar destinatário → Informar valor →
Revisar → Confirmar → Resultado concluído → Comprovante.

### Fluxo D --- Transferência pendente

Dashboard → Transferir → Selecionar destinatário → Informar valor →
Revisar → Confirmar → Resultado pendente → Detalhe da transação.

### Fluxo E --- Transferência com falha

Dashboard → Transferir → Selecionar destinatário → Informar valor →
Revisar → Confirmar → Resultado com falha.

## 14. Critérios de aceite do design

O protótipo estará pronto para orientar a implementação quando:

-   Todas as telas obrigatórias do MVP estiverem desenhadas.
-   Os três resultados de transferência estiverem representados.
-   Os componentes reutilizáveis tiverem variantes de estado.
-   O fluxo de transferência puder ser percorrido do início ao fim.
-   Valores, destinatários e status estiverem legíveis e consistentes.
-   Houver estados vazios, carregamento e erro nas telas relevantes.
-   O layout funcionar em uma largura Android de referência de 360 dp.
-   Não houver elementos que sugiram movimentação de dinheiro real no
    ambiente demonstrativo.

------------------------------------------------------------------------

## 15. Orientação para geração das telas no Figma

Use este documento como fonte de verdade. Gere primeiro os fundamentos
visuais e os componentes; depois, construa as telas do MVP e conecte os
fluxos de protótipo.

Priorize fidelidade a padrões de aplicativos financeiros, clareza das
informações e consistência entre telas. Não invente funcionalidades fora
do escopo sem sinalizá-las como futuras.

**Direção resumida:** uma carteira digital Android moderna, confiável e
minimalista, com dashboard objetivo, extrato fácil de consultar e fluxo
de transferência cuidadoso, transparente e com feedback explícito de
status.
