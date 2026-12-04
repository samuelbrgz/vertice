package br.com.vertice.vertice.service;

import br.com.vertice.vertice.Resultado;
import br.com.vertice.vertice.dto.ResultadoDTO;
import br.com.vertice.vertice.exception.NegocioException;
import br.com.vertice.vertice.repository.InscricaoRepository;
import br.com.vertice.vertice.repository.InscricaoRepositoryImpl;
import br.com.vertice.vertice.repository.ResultadoRepository;
import br.com.vertice.vertice.repository.ResultadoRepositoryImpl;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ResultadoService {
    private static final String VIOLACAO_UNIQUE = "23505";
    private static final String VIOLACAO_CHAVE_ESTRANGEIRA = "23503";

    private final ResultadoRepository repository = new ResultadoRepositoryImpl();
    private final InscricaoRepository inscricaoRepository = new InscricaoRepositoryImpl();

    private void validarFinalistas(Resultado r) throws SQLException, NegocioException {
        if(!inscricaoRepository.estaInscrita(r.getEquipe1Id(), r.getTorneioId()) || !inscricaoRepository.estaInscrita(r.getEquipe2Id(), r.getTorneioId())){
            throw new NegocioException("As duas equipes precisam estar inscritas nesse torneio.");
        }
    }

    public void cadastrarResultado(ResultadoDTO rdto) throws NegocioException {
        Resultado r;
        try {
            r = new Resultado(rdto.getTorneioId(), rdto.getEquipe1Id(), rdto.getEquipe2Id(), rdto.getPlacarEquipe1(), rdto.getPlacarEquipe2());
        } catch (IllegalArgumentException erro) {
            throw new NegocioException(erro.getMessage(), erro);
        }

        try {
            validarFinalistas(r);
            repository.salvarResultado(r);
        } catch (SQLException erro) {
            if (VIOLACAO_UNIQUE.equals(erro.getSQLState())) {
                throw new NegocioException("Esse torneio ja tem um resultado registrado.", erro);
            }
            if (VIOLACAO_CHAVE_ESTRANGEIRA.equals(erro.getSQLState())) {
                throw new NegocioException("O torneio ou uma das equipes nao existe mais.", erro);
            }
            throw new NegocioException("Não foi possível cadastrar o resultado.", erro);
        }
    }

    public List<ResultadoDTO> listarResultados() throws NegocioException {
        List<ResultadoDTO> listaRdto = new ArrayList<>();
        try {
            List<Resultado> resultados = repository.listarResultados();
            for (Resultado resultado : resultados) {
                ResultadoDTO dto = new ResultadoDTO(resultado.getId(), resultado.getTorneioId(), resultado.getEquipe1Id(), resultado.getEquipe2Id(),
                        resultado.getPlacarEquipe1(), resultado.getPlacarEquipe2(),
                        resultado.getNomeTorneio(), resultado.getNomeEquipe1(), resultado.getNomeEquipe2(), resultado.getCampeao());
                listaRdto.add(dto);
            }
        } catch (SQLException erro) {
            throw new NegocioException("Não foi possivel listar resultados.", erro);
        }
        return listaRdto;
    }

    public void excluirResultado(int id) throws NegocioException {
        try {
            repository.excluirResultado(id);
        } catch (SQLException erro) {
            throw new NegocioException("Não foi possível excluir o resultado.", erro);
        }
    }

    public void editarResultado(ResultadoDTO rdto) throws NegocioException {
        Resultado r;
        try {
            r = new Resultado(rdto.getId(), rdto.getTorneioId(), rdto.getEquipe1Id(), rdto.getEquipe2Id(), rdto.getPlacarEquipe1(), rdto.getPlacarEquipe2());
            validarFinalistas(r);
            repository.editarResultado(r);
        } catch (IllegalArgumentException erro) {
            throw new NegocioException(erro.getMessage(), erro);
        } catch (SQLException erro) {
            if (VIOLACAO_UNIQUE.equals(erro.getSQLState())) {
                throw new NegocioException("Esse torneio ja tem um resultado registrado.", erro);
            }
            if (VIOLACAO_CHAVE_ESTRANGEIRA.equals(erro.getSQLState())) {
                throw new NegocioException("O torneio ou uma das equipes nao existe mais.", erro);
            }
            throw new NegocioException("Não foi possível editar o resultado.", erro);
        }
    }
}