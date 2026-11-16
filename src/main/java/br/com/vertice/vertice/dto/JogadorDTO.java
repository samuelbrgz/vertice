package br.com.vertice.vertice.dto;

public class JogadorDTO {
    private int id;
    private String nome;
    private int equipeId;
    private String nomeEquipe;

    // Cadastro
    public JogadorDTO(String nome, int equipeId) {
        this.nome = nome;
        this.equipeId = equipeId;
    }

    // Edição
    public JogadorDTO(int id, String nome, int equipeId) {
        this.id = id;
        this.nome = nome;
        this.equipeId = equipeId;
    }

    // Listagem
    public JogadorDTO(int id, String nome, int equipeId, String nomeEquipe) {
        this.id = id;
        this.nome = nome;
        this.equipeId = equipeId;
        this.nomeEquipe = nomeEquipe;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getEquipeId() {
        return equipeId;
    }

    public String getNomeEquipe() {
        return nomeEquipe;
    }
}