from fastapi import FastAPI


app = FastAPI(title="Fintech Wallet")


@app.get(
    "/health",
    summary="Verificar se o serviço responde",
    description=(
        "Verifica apenas se o serviço responde. "
        "Não verifica a saúde de bancos de dados ou integrações."
    ),
)
def health() -> dict[str, str]:
    return {"status": "ok"}
