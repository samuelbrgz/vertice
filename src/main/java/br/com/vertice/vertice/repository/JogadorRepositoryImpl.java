/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.vertice.vertice.repository;


import br.com.vertice.vertice.Jogador;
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
public class JogadorRepositoryImpl implements JogadorRepository {

    @Override
    public void salvarJogador(Jogador j) throws SQLException {
        try(Connection conexao = ConnectionFactory.getConnection()){
            String sql = "INSERT INTO jogador (nome, equipe_id) values (? , ?)";

            
                try(PreparedStatement insercaoJogador = conexao.prepareStatement(sql);){
                
                insercaoJogador.setString(1, j.getNome());
                insercaoJogador.setInt(2, j.getEquipeId());

                insercaoJogador.executeUpdate();
  
            } 
        }
    }

    @Override
     public List<Jogador> listarJogadores() throws SQLException{
         String sql = "SELECT jogador.id, jogador.nome, jogador.equipe_id, equipe.nome AS nome_equipe\n"
                 + "FROM jogador\n"
                 + "JOIN equipe ON jogador.equipe_id = equipe.id\n"
                 + "ORDER BY equipe.nome, jogador.nome";
         
         List<Jogador> jogadores = new ArrayList<>();
         
         try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement comando = conexao.prepareStatement(sql);  ResultSet resultado = comando.executeQuery()){
             while(resultado.next()){
                 int id = resultado.getInt("id");
                 int equipeId = resultado.getInt("equipe_id");
                 String nome = resultado.getString("nome");
                 String nomeEquipe = resultado.getString("nome_equipe");
                 
                 Jogador j = new Jogador(nome, id, nomeEquipe, equipeId);
                 jogadores.add(j);
             }
         }
         
         return jogadores;
     }

    @Override
    public void excluirJogador(int id) throws SQLException {
         String sql = "DELETE FROM jogador WHERE id = ?";
         try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement comando = conexao.prepareStatement(sql)){
             comando.setInt(1, id);
             comando.executeUpdate();
         }
    }

    @Override
    public void editarJogador(Jogador j) throws SQLException {
        String sql = "UPDATE jogador SET nome = ?, equipe_id = ? WHERE id = ?";
          try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement atualizaJogador = conexao.prepareStatement(sql)){
            
                
                atualizaJogador.setString(1, j.getNome());
                atualizaJogador.setInt(2,j.getEquipeId());
                atualizaJogador.setInt(3, j.getId());
            

                atualizaJogador.executeUpdate();
  
            
         }
    }
    
    @Override
    public int contarJogadoresDaEquipe(int equipeId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM jogador WHERE equipe_id = ?";
        try (Connection conexao = ConnectionFactory.getConnection(); PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, equipeId);
            try (ResultSet resultado = comando.executeQuery()) {
                resultado.next();
                return resultado.getInt(1);
            }
        }
    }
    
}
