/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.vertice.vertice.repository;

import br.com.vertice.vertice.Torneio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author samuelborges
 */
public class TorneioRepositoryImpl implements TorneioRepository {

    @Override
    public void salvarTorneio(Torneio e) throws SQLException {
        String sql = "INSERT INTO torneio (nome) VALUES (?)";
        try(Connection conexao = ConnectionFactory.getConnection()){
            try(PreparedStatement insercaoTorneio = conexao.prepareStatement(sql);){
                   insercaoTorneio.setString(1, e.getNome());
                   insercaoTorneio.executeUpdate();
            }
        };
    }

    @Override
    public List<Torneio> listarTorneios() throws SQLException {
        String sql = "SELECT id, nome FROM torneio ORDER BY nome";
        List<Torneio> torneios = new ArrayList<>();
        try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement comando = conexao.prepareStatement(sql);  ResultSet resultado = comando.executeQuery()){
            while(resultado.next()){
                int id = resultado.getInt("id");
                String nome = resultado.getString("nome");
                Torneio torneio = new Torneio(nome, id);
                torneios.add(torneio);
            }
        }
        return torneios;
    }

    @Override
    public void excluirTorneio(int id) throws SQLException {
        String sql = "DELETE FROM torneio WHERE id = ?";
         try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement excluirTorneio = conexao.prepareStatement(sql)){
             excluirTorneio.setInt(1, id);
             excluirTorneio.executeUpdate();
         }
    }

    @Override
    public void editarTorneio(Torneio e) throws SQLException {
        String sql = "UPDATE torneio SET nome = ? WHERE id = ?";
        try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement editarTorneio = conexao.prepareStatement(sql)){
            editarTorneio.setString(1, e.getNome());
            editarTorneio.setInt(2, e.getId());
            editarTorneio.executeUpdate();
        }
    }
    
}
