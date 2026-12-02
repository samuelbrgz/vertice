/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.vertice.vertice.repository;

import br.com.vertice.vertice.Torneio;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author samuelborges
 */
public interface TorneioRepository {
    public void salvarTorneio(Torneio e) throws SQLException;
    public List<Torneio> listarTorneios() throws SQLException;
    public void excluirTorneio(int id) throws SQLException;
    public void editarTorneio(Torneio e) throws SQLException;
}
