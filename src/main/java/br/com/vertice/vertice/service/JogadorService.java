package br.com.vertice.vertice.service;

import br.com.vertice.vertice.Jogador;
import br.com.vertice.vertice.dto.JogadorDTO;
import br.com.vertice.vertice.exception.NegocioException;
import br.com.vertice.vertice.repository.JogadorRepository;
import br.com.vertice.vertice.repository.JogadorRepositoryImpl;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JogadorService {

    private static final String VIOLACAO_CHAVE_ESTRANGEIRA = "23503";

    private final JogadorRepository repository = new JogadorRepositoryImpl();

    public void cadastrarJogador(JogadorDTO jdto) throws NegocioException {
        try {
            Jogador j = new Jogador(jdto.getNome(), jdto.getEquipeId());
            repository.salvarJogador(j);
        } catch (IllegalArgumentException erro) {
            throw new NegocioException(erro.getMessage(), erro);
        } catch (SQLException erro) {
            if (VIOLACAO_CHAVE_ESTRANGEIRA.equals(erro.getSQLState())) {
                throw new NegocioException("A equipe selecionada não existe mais.", erro);
            }
            throw new NegocioException("Não foi possível cadastrar o jogador.", erro);
        }
    }

    public List<JogadorDTO> listarJogadores() throws NegocioException {
        List<JogadorDTO> listaDTO = new ArrayList<>();
        try {
            for (Jogador j : repository.listarJogadores()) {
                listaDTO.add(new JogadorDTO(j.getId(), j.getNome(), j.getEquipeId(), j.getNomeEquipe()));
            }
        } catch (SQLException erro) {
            throw new NegocioException("Não foi possível carregar os jogadores.", erro);
        }
        return listaDTO;
    }

    public void editarJogador(JogadorDTO jdto) throws NegocioException {
        try {
            
            Jogador j = new Jogador(jdto.getNome(), jdto.getId(), null, jdto.getEquipeId());
            repository.editarJogador(j);
        } catch (IllegalArgumentException erro) {
            throw new NegocioException(erro.getMessage(), erro);
        } catch (SQLException erro) {
            if (VIOLACAO_CHAVE_ESTRANGEIRA.equals(erro.getSQLState())) {
                throw new NegocioException("A equipe selecionada não existe mais.", erro);
            }
            throw new NegocioException("Não foi possível editar o jogador.", erro);
        }
    }

    public void excluirJogador(int id) throws NegocioException {
        try {
            repository.excluirJogador(id);
        } catch (SQLException erro) {
            throw new NegocioException("Não foi possível excluir o jogador.", erro);
        }
    }
}