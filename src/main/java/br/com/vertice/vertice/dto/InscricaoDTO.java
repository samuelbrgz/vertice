package br.com.vertice.vertice.dto;

public class InscricaoDTO {
    private int id;
    private int equipeId;
    private int torneioId;
    private String nomeEquipe;
    private String nomeTorneio;

  
    public InscricaoDTO(int equipeId, int torneioId) {
        this.equipeId = equipeId;
        this.torneioId = torneioId;
    }


    public InscricaoDTO(int id, int equipeId, int torneioId) {
        this.id = id;
        this.equipeId = equipeId;
        this.torneioId = torneioId;
    }


    public InscricaoDTO(int id, int equipeId, int torneioId, String nomeEquipe, String nomeTorneio) {
        this.id = id;
        this.equipeId = equipeId;
        this.torneioId = torneioId;
        this.nomeEquipe = nomeEquipe;
        this.nomeTorneio = nomeTorneio;
    }

    public int getId() {
        return id;
    }

    public int getEquipeId() {
        return equipeId;
    }

    public int getTorneioId() {
        return torneioId;
    }

    public String getNomeEquipe() {
        return nomeEquipe;
    }

    public String getNomeTorneio() {
        return nomeTorneio;
    }
}