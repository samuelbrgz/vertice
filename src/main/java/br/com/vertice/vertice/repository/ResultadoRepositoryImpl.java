package br.com.vertice.vertice.repository;

import br.com.vertice.vertice.Resultado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ResultadoRepositoryImpl implements ResultadoRepository {

    @Override
    public void salvarResultado(Resultado r) throws SQLException {
        String sql = "INSERT INTO resultado (torneio_id, equipe1_id, equipe2_id, placar_equipe1, placar_equipe2) VALUES (?, ?, ?, ?, ?)";
        try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement insercaoResultado = conexao.prepareStatement(sql)){
            insercaoResultado.setInt(1, r.getTorneioId());
            insercaoResultado.setInt(2, r.getEquipe1Id());
            insercaoResultado.setInt(3, r.getEquipe2Id());
            insercaoResultado.setInt(4, r.getPlacarEquipe1());
            insercaoResultado.setInt(5, r.getPlacarEquipe2());
            insercaoResultado.executeUpdate();
        }
    }

    @Override
    public List<Resultado> listarResultados() throws SQLException {
        String sql = "SELECT resultado.id, resultado.torneio_id, resultado.equipe1_id, resultado.equipe2_id,\n"
                + "resultado.placar_equipe1, resultado.placar_equipe2,\n"
                + "torneio.nome AS nome_torneio, e1.nome AS nome_equipe1, e2.nome AS nome_equipe2\n"
                + "FROM resultado\n"
                + "JOIN torneio ON resultado.torneio_id = torneio.id\n"
                + "JOIN equipe e1 ON resultado.equipe1_id = e1.id\n"
                + "JOIN equipe e2 ON resultado.equipe2_id = e2.id\n"
                + "ORDER BY torneio.nome";
        
        List<Resultado> resultados = new ArrayList<>();
        
        try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement comando = conexao.prepareStatement(sql);  ResultSet resultado = comando.executeQuery()){
            while(resultado.next()){
                int id = resultado.getInt("id");
                int torneioId = resultado.getInt("torneio_id");
                int equipe1Id = resultado.getInt("equipe1_id");
                int equipe2Id = resultado.getInt("equipe2_id");
                int placarEquipe1 = resultado.getInt("placar_equipe1");
                int placarEquipe2 = resultado.getInt("placar_equipe2");
                String nomeTorneio = resultado.getString("nome_torneio");
                String nomeEquipe1 = resultado.getString("nome_equipe1");
                String nomeEquipe2 = resultado.getString("nome_equipe2");
                
                Resultado r = new Resultado(id, torneioId, equipe1Id, equipe2Id, placarEquipe1, placarEquipe2, nomeTorneio, nomeEquipe1, nomeEquipe2);
                resultados.add(r);
            }
        }
        
        return resultados;
    }

    @Override
    public void excluirResultado(int id) throws SQLException {
        String sql = "DELETE FROM resultado WHERE id = ?";
         try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement excluirResultado = conexao.prepareStatement(sql)){
             excluirResultado.setInt(1, id);
             excluirResultado.executeUpdate();
         }
    }

    @Override
    public void editarResultado(Resultado r) throws SQLException {
        String sql = "UPDATE resultado SET torneio_id = ?, equipe1_id = ?, equipe2_id = ?, placar_equipe1 = ?, placar_equipe2 = ? WHERE id = ?";
        try(Connection conexao = ConnectionFactory.getConnection(); PreparedStatement editarResultado = conexao.prepareStatement(sql)){
            editarResultado.setInt(1, r.getTorneioId());
            editarResultado.setInt(2, r.getEquipe1Id());
            editarResultado.setInt(3, r.getEquipe2Id());
            editarResultado.setInt(4, r.getPlacarEquipe1());
            editarResultado.setInt(5, r.getPlacarEquipe2());
            editarResultado.setInt(6, r.getId());
            editarResultado.executeUpdate();
        }
    }
    
}