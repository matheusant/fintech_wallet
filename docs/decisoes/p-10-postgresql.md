# P-10 — PostgreSQL para o backend do MVP

Decisão aprovada no [registro de pendências](../PENDENCIAS.md).

## Contexto e decisão

O primeiro MVP precisa persistir contas, transferências e movimentações
fictícias e cumprir as [garantias aprovadas na P-07](../escopo-mvp.md#registro-de-movimentações).
A escolha do banco estava em aberto até esta decisão.

O PostgreSQL será o banco de dados principal do backend FastAPI e armazenará
os dados persistentes do MVP, incluindo contas, transferências e
movimentações fictícias. O backend confirma o saldo e as operações
financeiras. No Android, o Room permanece como
[cache de leitura](../escopo-mvp.md#persistência-local), conforme a P-08.

## Garantias e verificação

A escolha atende à necessidade de uma base transacional para os registros
das transferências. A implementação usará recursos transacionais e uma
estratégia de controle de concorrência para cumprir as regras de atomicidade
e proteção do saldo.

Os testes de integração de atomicidade, idempotência e concorrência deverão
executar contra PostgreSQL. A adoção do banco, por si só, não comprova essas
garantias. Elas precisam ser implementadas e verificadas pelos testes.

## Planejamento técnico

Ficam para o planejamento técnico as versões, bibliotecas Python, migrações,
modelagem, estratégia específica de bloqueio ou isolamento, tratamento de
falhas e forma de executar o banco localmente. Docker poderá ser avaliado
como opção.
