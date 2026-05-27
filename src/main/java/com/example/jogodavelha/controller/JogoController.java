package com.example.jogodavelha.controller; // Mude para o package principal do seu projeto

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class JogoController {

    private String[][] tabuleiro = {{" ", " ", " "}, {" ", " ", " "}, {" ", " ", " "}};
    private String vencedor = null;
    private boolean finalizado = false;
    private List<String> jogadores = new ArrayList<>();

    @GetMapping("/jogar/estado")
    public ResponseEntity<?> getEstado() {
        return ResponseEntity.ok(new EstadoJogo(tabuleiro, vencedor, finalizado));
    }

    @PostMapping("/conectar")
    public ResponseEntity<?> conectar(@RequestBody String nome) {
        String nomeLimpo = nome.replace("\"", "").trim();
        if (jogadores.size() < 2) {
            jogadores.add(nomeLimpo);
            String simbolo = jogadores.size() == 1 ? "X" : "O";
            return ResponseEntity.ok(new RespostaConectar(simbolo));
        }
        return ResponseEntity.badRequest().body("Sala cheia");
    }

    @PostMapping("/jogar")
    public ResponseEntity<Void> jogar(@RequestBody Jogada jogada) {
        if (!finalizado && tabuleiro[jogada.getX()][jogada.getY()].equals(" ")) {
            tabuleiro[jogada.getX()][jogada.getY()] = jogada.getSimbolo();
            verificarVencedor();
        }
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/conectar/reset")
    public ResponseEntity<Void> resetTotal() {
        this.jogadores.clear();
        this.vencedor = null;
        this.finalizado = false;
        this.tabuleiro = new String[][]{{" ", " ", " "}, {" ", " ", " "}, {" ", " ", " "}};
        return ResponseEntity.ok().build();
    }

    private void verificarVencedor() {
        for (int i = 0; i < 3; i++) {
            if (!tabuleiro[i][0].equals(" ") && tabuleiro[i][0].equals(tabuleiro[i][1]) && tabuleiro[i][0].equals(tabuleiro[i][2])) vencedor = tabuleiro[i][0];
            if (!tabuleiro[0][i].equals(" ") && tabuleiro[0][i].equals(tabuleiro[1][i]) && tabuleiro[0][i].equals(tabuleiro[2][i])) vencedor = tabuleiro[0][i];
        }
        if (!tabuleiro[0][0].equals(" ") && tabuleiro[0][0].equals(tabuleiro[1][1]) && tabuleiro[0][0].equals(tabuleiro[2][2])) vencedor = tabuleiro[0][0];
        if (!tabuleiro[0][2].equals(" ") && tabuleiro[0][2].equals(tabuleiro[1][1]) && tabuleiro[0][2].equals(tabuleiro[2][0])) vencedor = tabuleiro[0][2];
        if (vencedor != null) finalizado = true;
        else {
            boolean empate = true;
            for(String[] l : tabuleiro) for(String c : l) if(c.equals(" ")) empate = false;
            if(empate) finalizado = true;
        }
    }
}

class EstadoJogo {
    public String[][] tabuleiro; public String vencedor; public boolean finalizado;
    public EstadoJogo(String[][] t, String v, boolean f) { this.tabuleiro = t; this.vencedor = v; this.finalizado = f; }
}
class RespostaConectar { public String simbolo; public RespostaConectar(String s) { this.simbolo = s; } }
class Jogada {
    private int x, y; private String simbolo;
    public int getX() { return x; } public void setX(int x) { this.x = x; }
    public int getY() { return y; } public void setY(int y) { this.y = y; }
    public String getSimbolo() { return simbolo; } public void setSimbolo(String s) { this.simbolo = s; }
}