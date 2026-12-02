/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.vertice.vertice.service;

import br.com.vertice.vertice.Torneio;
import br.com.vertice.vertice.dto.TorneioDTO;
import br.com.vertice.vertice.exception.NegocioException;
import br.com.vertice.vertice.repository.TorneioRepository;
import br.com.vertice.vertice.repository.TorneioRepositoryImpl;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author samuelborges
 */
public class TorneioService {
    private static final String VIOLACAO_UNIQUE = "23505";
    private static final String VIOLACAO_CHAVE_ESTRANGEIRA = "23503";

    private final TorneioRepository repository = new TorneioRepositoryImpl();

    public void salvarTorneio(TorneioDTO t) throws NegocioException {
        Torneio to;
        try {
            to = new Torneio(t.getNomeTorneio());
        } catch (IllegalArgumentException erro) {
            throw new NegocioException(erro.getMessage(), erro);
        }

        try {
            repository.salvarTorneio(to);
        } catch (SQLException erro) {
            if (VIOLACAO_UNIQUE.equals(erro.getSQLState())) {
                throw new NegocioException("Já existe um torneio com esse nome.", erro);
            }
            throw new NegocioException("Não foi possível cadastrar o torneio.", erro);
        }
    }

    public List<TorneioDTO> listarTorneios() throws NegocioException {
        List<TorneioDTO> listaTdto = new ArrayList<>();
        try {
            List<Torneio> torneios = repository.listarTorneios();
            for (Torneio torneio : torneios) {
                TorneioDTO dto = new TorneioDTO(torneio.getNome(), torneio.getId());
                listaTdto.add(dto);
            }
        } catch (SQLException erro) {
            throw new NegocioException("Não foi possivel listar torneios.", erro);
        }
        return listaTdto;
    }

    public void excluirTorneio(int id) throws NegocioException {
        try {
            repository.excluirTorneio(id);
        } catch (SQLException erro) {
            if (VIOLACAO_CHAVE_ESTRANGEIRA.equals(erro.getSQLState())) {
                throw new NegocioException("Não é possivel excluir torneio que possui equipes cadastradas.", erro);
            }
            throw new NegocioException("Não foi possível excluir o torneio.", erro);
        }
    }

    public void editarTorneio(TorneioDTO t) throws NegocioException {
        Torneio to;
        try {
            to = new Torneio(t.getNomeTorneio(), t.getId());
            repository.editarTorneio(to);
        } catch (IllegalArgumentException erro) {
            throw new NegocioException(erro.getMessage(), erro);
        } catch (SQLException erro) {
            if (VIOLACAO_UNIQUE.equals(erro.getSQLState())) {
                throw new NegocioException("Já existe um torneio com esse nome.", erro);
            }
            throw new NegocioException("Não foi possível editar o torneio.", erro);
        }
    }
}
