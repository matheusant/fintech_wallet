# Backend do Fintech Wallet

Esta é a fundação do serviço local em FastAPI. A rota `GET /health` retorna
HTTP `200` e `{"status":"ok"}` quando o serviço atende à requisição. Essa
verificação cobre apenas a resposta do serviço. Ela não consulta o
PostgreSQL nem verifica integrações externas.

## Preparar o ambiente no Windows

Use o PowerShell no Windows, com o [uv](https://docs.astral.sh/uv/getting-started/installation/)
disponível no terminal e o Python 3.12. Se ainda precisar instalar o
Python 3.12, execute `uv python install 3.12`.

Na raiz do repositório, escolha o caminho para um ambiente virtual novo
e instale as dependências:

```powershell
$env:UV_PROJECT_ENVIRONMENT = Join-Path (Get-Location).Path '.venv'
if (Test-Path -LiteralPath $env:UV_PROJECT_ENVIRONMENT -ErrorAction Stop) {
    throw "Já existe um ambiente nesse caminho. Escolha outro caminho para esta instalação."
}
Set-Location .\backend
uv sync --locked --python 3.12
```

Se o caminho escolhido já estiver ocupado, use outro caminho absoluto em
`UV_PROJECT_ENVIRONMENT`. O comando `uv sync --locked` instala as versões
registradas em `uv.lock` e falha se o arquivo precisar ser atualizado.
Os próximos comandos usam o ambiente já sincronizado, sem ativação manual.

## Iniciar e consultar o serviço

No mesmo PowerShell, dentro de `backend`, execute:

```powershell
uv run --no-sync uvicorn wallet_api.main:app --host 127.0.0.1 --port 8000
```

Abra outro PowerShell e consulte a rota:

```powershell
curl.exe -i http://127.0.0.1:8000/health
```

Confira o status HTTP `200` e o corpo `{"status":"ok"}`. Para encerrar o
servidor, pressione `Ctrl+C` no terminal em que o Uvicorn está rodando.

## Executar o teste automatizado

No PowerShell em que você configurou o ambiente, dentro de `backend`,
execute:

```powershell
uv run --no-sync python -m pytest -q
```

O teste usa o `TestClient` para chamar a aplicação em memória e conferir
o status HTTP e o JSON. Você pode rodá-lo com o Uvicorn desligado.

## Solucionar erros de permissão

Se o cache padrão do `uv` estiver inacessível durante a instalação,
execute a sincronização com um cache temporário:

```powershell
uv --no-cache sync --locked --python 3.12
```

Se o mesmo erro ocorrer ao usar `uv run`, acrescente `--no-cache` antes
de `run`. Se o pytest avisar que não conseguiu gravar em
`backend/.pytest_cache`, desative o cache do pytest para essa execução:

```powershell
uv run --no-sync python -m pytest -q -p no:cacheprovider
```

Com as versões atuais, o Starlette emite este aviso ao carregar o
`TestClient`. O teste ainda pode passar com o aviso, que fica registrado
para avaliação posterior.

```text
StarletteDeprecationWarning: Using `httpx` with `starlette.testclient` is deprecated; install `httpx2` instead.
```
