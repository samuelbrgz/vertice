package br.com.vertice.vertice;

import br.com.vertice.vertice.dto.EquipeDTO;
import br.com.vertice.vertice.exception.NegocioException;
import br.com.vertice.vertice.service.EquipeService;
import br.com.vertice.vertice.ui.TelaCadastroInscricao;
import br.com.vertice.vertice.ui.TelaCadastroJogador;
import br.com.vertice.vertice.ui.TelaCadastroTorneio;
import java.util.List;

public class Vertice {

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            javax.swing.JFrame janela = new javax.swing.JFrame();
            janela.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
            janela.add(new TelaCadastroInscricao());
            janela.pack();
            janela.setLocationRelativeTo(null);
            janela.setVisible(true);
        });
    }
}