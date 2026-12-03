package br.com.vertice.vertice.repository;

import br.com.vertice.vertice.Inscricao;
import java.sql.SQLException;
import java.util.List;

public interface InscricaoRepository {
    public void salvarInscricao(Inscricao i) throws SQLException;
    public List<Inscricao> listarInscricoes() throws SQLException;
    public void excluirInscricao(int id) throws SQLException;
    public void editarInscricao(Inscricao i) throws SQLException;
    public boolean estaInscrita(int equipeId, int torneioId) throws SQLException;
}