/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.vertice.vertice.repository;

import br.com.vertice.vertice.Jogador;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author samuelborges
 */
public interface JogadorRepository {
    public void salvarJogador(Jogador j) throws SQLException;
    public List<Jogador> listarJogadores() throws SQLException;
    public void excluirJogador(int id) throws SQLException;
    public void editarJogador(Jogador j) throws SQLException;
    int contarJogadoresDaEquipe(int equipeId) throws SQLException;

}
