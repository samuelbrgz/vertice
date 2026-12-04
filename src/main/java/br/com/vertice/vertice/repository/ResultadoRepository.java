package br.com.vertice.vertice.repository;

import br.com.vertice.vertice.Resultado;
import java.sql.SQLException;
import java.util.List;

public interface ResultadoRepository {
    public void salvarResultado(Resultado r) throws SQLException;
    public List<Resultado> listarResultados() throws SQLException;
    public void excluirResultado(int id) throws SQLException;
    public void editarResultado(Resultado r) throws SQLException;
}