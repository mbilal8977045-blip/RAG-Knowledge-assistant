from fastapi import FastAPI


app = FastAPI(title="RAG Knowledge Assistant", description="A FastAPI application for RAG Knowledge Assistant", version="1.0.0")

@app.get("/health", tags=["Health"])
async def health_check():
    return {"status": "healthy"}