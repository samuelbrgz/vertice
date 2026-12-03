package br.com.vertice.vertice.service;

import br.com.vertice.vertice.Inscricao;
import br.com.vertice.vertice.dto.InscricaoDTO;
import br.com.vertice.vertice.exception.NegocioException;
import br.com.vertice.vertice.repository.InscricaoRepository;
import br.com.vertice.vertice.repository.InscricaoRepositoryImpl;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InscricaoService {
    private static final String VIOLACAO_UNIQUE = "23505";
    private static final String VIOLACAO_CHAVE_ESTRANGEIRA = "23503";

    private final InscricaoRepository repository = new InscricaoRepositoryImpl();

    public void cadastrarInscricao(InscricaoDTO idto) throws NegocioException {
        Inscricao i;
        try {
            i = new Inscricao(idto.getEquipeId(), idto.getTorneioId());
        } catch (IllegalArgumentException erro) {
            throw new NegocioException(erro.getMessage(), erro);
        }

        try {
            repository.salvarInscricao(i);
        } catch (SQLException erro) {
            if (VIOLACAO_UNIQUE.equals(erro.getSQLState())) {
                throw new NegocioException("Essa equipe ja esta inscrita nesse torneio.", erro);
            }
            if (VIOLACAO_CHAVE_ESTRANGEIRA.equals(erro.getSQLState())) {
                throw new NegocioException("A equipe ou o torneio selecionado nao existe mais.", erro);
            }
            throw new NegocioException("Não foi possível cadastrar a inscrição.", erro);
        }
    }

    public List<InscricaoDTO> listarInscricoes() throws NegocioException {
        List<InscricaoDTO> listaIdto = new ArrayList<>();
        try {
            List<Inscricao> inscricoes = repository.listarInscricoes();
            for (Inscricao inscricao : inscricoes) {
                InscricaoDTO dto = new InscricaoDTO(inscricao.getId(), inscricao.getEquipeId(), inscricao.getTorneioId(), inscricao.getNomeEquipe(), inscricao.getNomeTorneio());
                listaIdto.add(dto);
            }
        } catch (SQLException erro) {
            throw new NegocioException("Não foi possivel listar inscrições.", erro);
        }
        return listaIdto;
    }

    public void excluirInscricao(int id) throws NegocioException {
        try {
            repository.excluirInscricao(id);
        } catch (SQLException erro) {
            throw new NegocioException("Não foi possível excluir a inscrição.", erro);
        }
    }

    public void editarInscricao(InscricaoDTO idto) throws NegocioException {
        Inscricao i;
        try {
            i = new Inscricao(idto.getId(), idto.getEquipeId(), idto.getTorneioId());
            repository.editarInscricao(i);
        } catch (IllegalArgumentException erro) {
            throw new NegocioException(erro.getMessage(), erro);
        } catch (SQLException erro) {
            if (VIOLACAO_UNIQUE.equals(erro.getSQLState())) {
                throw new NegocioException("Essa equipe ja esta inscrita nesse torneio.", erro);
            }
            if (VIOLACAO_CHAVE_ESTRANGEIRA.equals(erro.getSQLState())) {
                throw new NegocioException("A equipe ou o torneio selecionado nao existe mais.", erro);
            }
            throw new NegocioException("Não foi possível editar a inscrição.", erro);
        }
    }
}