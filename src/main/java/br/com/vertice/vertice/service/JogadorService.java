package br.com.vertice.vertice.service;

import br.com.vertice.vertice.Jogador;
import br.com.vertice.vertice.dto.JogadorDTO;
import br.com.vertice.vertice.exception.NegocioException;
import br.com.vertice.vertice.repository.JogadorRepository;
import br.com.vertice.vertice.repository.JogadorRepositoryImpl;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

public class JogadorService {

    private static final String VIOLACAO_CHAVE_ESTRANGEIRA = "23503";
    private static final int MAXIMO_JOGADORES = 6;

    private final JogadorRepository repository = new JogadorRepositoryImpl();
    


    public void cadastrarJogador(JogadorDTO jdto) throws NegocioException{
        try {
            Jogador j = new Jogador(jdto.getNome(), jdto.getEquipeId());
            if (repository.contarJogadoresDaEquipe(jdto.getEquipeId()) >= MAXIMO_JOGADORES) {
                throw new NegocioException("A equipe já possui " + MAXIMO_JOGADORES + " jogadores.");
            }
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
    
    public List<JogadorDTO> listarJogadores() throws NegocioException{
        List<JogadorDTO> listaJdto = new ArrayList<>();
        try
        {
            List<Jogador> jogadores = repository.listarJogadores();
            for(Jogador jogador : jogadores){
                JogadorDTO dto = new JogadorDTO(jogador.getId(), jogador.getNome(), jogador.getEquipeId(), jogador.getNomeEquipe());
                listaJdto.add(dto);
            }
        } catch(SQLException erro){
            throw new NegocioException("Não foi possivel listar jogadores.", erro);
        }
        return listaJdto;
    }
    public void excluirJogador(int id) throws NegocioException{
         try {
             repository.excluirJogador(id);
         } catch (SQLException erro) {
            throw new NegocioException("Não foi possível excluir o jogador.", erro);
        }
     }
     public void editarJogador(JogadorDTO jdto) throws NegocioException{
         Jogador j;
         try {
            j = new Jogador(jdto.getId(), jdto.getNome(), jdto.getEquipeId());
             repository.editarJogador(j);
         } catch (IllegalArgumentException erro){
             throw new NegocioException(erro.getMessage(), erro);
         } catch(SQLException erro){
             if (VIOLACAO_CHAVE_ESTRANGEIRA.equals(erro.getSQLState())) {
                 throw new NegocioException("A equipe selecionada não existe mais.", erro);
             }
             throw new NegocioException("Não foi possível editar o jogador.", erro);
         }
     }
}