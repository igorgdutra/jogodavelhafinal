const API_URL = "http://localhost:8080";

async function apiConectar(nome) {
    const res = await fetch(`${API_URL}/conectar`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(nome)
    });
    if (!res.ok) throw new Error("Erro ao conectar");
    return res.json();
}

async function apiGetEstado() {
    const res = await fetch(`${API_URL}/jogar/estado`);
    return res.json();
}

async function apiJogar(x, y) {
    const info = document.getElementById("info-player").innerText;
    const simbolo = info.includes("(X)") ? "X" : "O";
    await fetch(`${API_URL}/jogar`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ x, y, simbolo })
    });
}