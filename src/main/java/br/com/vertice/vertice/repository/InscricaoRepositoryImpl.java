package br.com.vertice.vertice.repository;

import br.com.vertice.vertice.Inscricao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InscricaoRepositoryImpl implements InscricaoRepository {

    @Override
    public void salvarInscricao(Inscricao i) throws SQLException {
        String sql = "INSERT INTO inscricao (equipe_id, torneio_id) VALUES (?, ?)";
        try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement insercaoInscricao = conexao.prepareStatement(sql)){
            insercaoInscricao.setInt(1, i.getEquipeId());
            insercaoInscricao.setInt(2, i.getTorneioId());
            insercaoInscricao.executeUpdate();
        }
    }

    @Override
    public List<Inscricao> listarInscricoes() throws SQLException {
        String sql = "SELECT inscricao.id, inscricao.equipe_id, inscricao.torneio_id, equipe.nome AS nome_equipe, torneio.nome AS nome_torneio\n"
                + "FROM inscricao\n"
                + "JOIN equipe ON inscricao.equipe_id = equipe.id\n"
                + "JOIN torneio ON inscricao.torneio_id = torneio.id\n"
                + "ORDER BY torneio.nome, equipe.nome";
        
        List<Inscricao> inscricoes = new ArrayList<>();
        
        try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement comando = conexao.prepareStatement(sql);  ResultSet resultado = comando.executeQuery()){
            while(resultado.next()){
                int id = resultado.getInt("id");
                int equipeId = resultado.getInt("equipe_id");
                int torneioId = resultado.getInt("torneio_id");
                String nomeEquipe = resultado.getString("nome_equipe");
                String nomeTorneio = resultado.getString("nome_torneio");
                
                Inscricao inscricao = new Inscricao(id, equipeId, torneioId, nomeEquipe, nomeTorneio);
                inscricoes.add(inscricao);
            }
        }
        
        return inscricoes;
    }

    @Override
    public void excluirInscricao(int id) throws SQLException {
        String sql = "DELETE FROM inscricao WHERE id = ?";
         try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement excluirInscricao = conexao.prepareStatement(sql)){
             excluirInscricao.setInt(1, id);
             excluirInscricao.executeUpdate();
         }
    }

    @Override
    public void editarInscricao(Inscricao i) throws SQLException {
        String sql = "UPDATE inscricao SET equipe_id = ?, torneio_id = ? WHERE id = ?";
        try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement editarInscricao = conexao.prepareStatement(sql)){
            editarInscricao.setInt(1, i.getEquipeId());
            editarInscricao.setInt(2, i.getTorneioId());
            editarInscricao.setInt(3, i.getId());
            editarInscricao.executeUpdate();
        }
    }
    
    @Override
    public boolean estaInscrita(int equipeId, int torneioId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM inscricao WHERE equipe_id = ? AND torneio_id = ?";
        try (Connection conexao = ConnectionFactory.getConnection(); PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setInt(1, equipeId);
            comando.setInt(2, torneioId);
            try (ResultSet resultado = comando.executeQuery()) {
                resultado.next();
                return resultado.getInt(1) > 0;
            }
        }
    }
    
}