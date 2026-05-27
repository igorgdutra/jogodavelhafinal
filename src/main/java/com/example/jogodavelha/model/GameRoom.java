package com.example.jogodavelha.model;

import java.io.Serializable;

public class GameRoom implements Serializable {
    private char[][] tabuleiro;
    private int contagemJogadores = 0;
    private char turnoAtual = 'X';
    private boolean finalizado = false;

    public GameRoom() {
        tabuleiro = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) tabuleiro[i][j] = ' ';
        }
    }

    public char[][] obterTabuleiro() { return tabuleiro; }
    public int obterContagemJogadores() { return contagemJogadores; }
    public void incrementarContagemJogadores() { contagemJogadores++; }
    public char obterTurnoAtual() { return turnoAtual; }
    public void trocarTurno() { turnoAtual = (turnoAtual == 'X') ? 'O' : 'X'; }
    public boolean estaFinalizado() { return finalizado; }
    public void definirFinalizado(boolean f) { this.finalizado = f; }
    public void definirCelula(int l, int c, char j) { tabuleiro[l][c] = j; }
}