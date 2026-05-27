package com.example.jogodavelha.service;

import com.example.jogodavelha.interfaces.GameService;
import com.example.jogodavelha.model.GameRoom;
import com.example.jogodavelha.utils.Validator;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class GameServiceImpl extends UnicastRemoteObject implements GameService {
    private GameRoom gameRoom;

    public GameServiceImpl() throws RemoteException {
        super();
        this.gameRoom = new GameRoom();
    }

    @Override
    public synchronized String conectarJogador(String nome) throws RemoteException {
        int qtd = gameRoom.obterContagemJogadores();
        if (qtd < 2) {
            gameRoom.incrementarContagemJogadores();
            return qtd == 0 ? "X" : "O";
        }
        return "Sala cheia";
    }

    @Override
    public synchronized boolean fazerJogada(int l, int c, String j) throws RemoteException {
        if (gameRoom.estaFinalizado()) return false;
        char p = j.charAt(0);
        if (gameRoom.obterTurnoAtual() != p) return false;

        if (Validator.isValidMove(gameRoom.obterTabuleiro(), l, c)) {
            gameRoom.definirCelula(l, c, p);
            String v = Validator.checkWinner(gameRoom.obterTabuleiro());
            if (v != null) gameRoom.definirFinalizado(true);
            else gameRoom.trocarTurno();
            return true;
        }
        return false;
    }

    @Override
    public String[][] obterTabuleiro() throws RemoteException {
        char[][] b = gameRoom.obterTabuleiro();
        String[][] res = new String[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) res[i][j] = String.valueOf(b[i][j]);
        }
        return res;
    }

    @Override
    public String verificarVencedor() throws RemoteException {
        return Validator.checkWinner(gameRoom.obterTabuleiro());
    }

    @Override
    public String obterTurnoAtual() throws RemoteException {
        return String.valueOf(gameRoom.obterTurnoAtual());
    }

    @Override
    public boolean jogoFinalizado() throws RemoteException {
        return gameRoom.estaFinalizado();
    }
}