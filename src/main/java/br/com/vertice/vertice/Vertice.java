package br.com.vertice.vertice;

import br.com.vertice.vertice.ui.TelaPrincipal;


public class Vertice {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }
}