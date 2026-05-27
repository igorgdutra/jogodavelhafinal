async function entrar() {
    const nome = document.getElementById("input-nome").value;
    if (!nome) return alert("Digite o nome!");
    try {
        const res = await apiConectar(nome);
        if (res.simbolo) {
            document.getElementById("tela-login").style.display = "none";
            document.getElementById("tela-jogo").style.display = "block";
            document.getElementById("info-player").innerText = `Jogador: ${nome} (${res.simbolo})`;
            criarTabuleiro();
            setInterval(atualizarJogo, 1000);
        }
    } catch (e) {
        alert("Erro: Verifique se o servidor está rodando.");
    }
}

function criarTabuleiro() {
    const board = document.getElementById("board");
    board.innerHTML = "";
    for (let i = 0; i < 9; i++) {
        const cell = document.createElement("div");
        cell.className = "cell";
        cell.onclick = () => fazerJogada(i);
        board.appendChild(cell);
    }
}

async function fazerJogada(index) {
    await apiJogar(Math.floor(index / 3), index % 3);
}

async function atualizarJogo() {
    try {
        const estado = await apiGetEstado();
        const celulas = document.querySelectorAll(".cell");
        const msgStatus = document.getElementById("status-message");

        estado.tabuleiro.flat().forEach((valor, i) => {
            celulas[i].innerText = (valor === " " || !valor) ? "" : valor;
            celulas[i].className = `cell ${valor === 'X' ? 'red' : valor === 'O' ? 'blue' : ''}`;
        });

        if (estado.vencedor || estado.finalizado) {
            msgStatus.innerText = estado.vencedor ? `🎉 VENCEU: ${estado.vencedor}` : "⚖️ EMPATE";
            msgStatus.style.display = "block";
        } else {
            msgStatus.style.display = "none";
        }
    } catch (e) {}
}

async function terminarJogo() {
    if (confirm("Resetar partida e sair?")) {
        try {
            await fetch(`http://localhost:8080/conectar/reset`, { method: 'DELETE' });
        } catch (e) {}
        window.location.reload();
    }
}