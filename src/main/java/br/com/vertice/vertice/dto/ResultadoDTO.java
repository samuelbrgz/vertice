package br.com.vertice.vertice.dto;

public class ResultadoDTO {
    private int id;
    private int torneioId;
    private int equipe1Id;
    private int equipe2Id;
    private int placarEquipe1;
    private int placarEquipe2;
    private String nomeTorneio;
    private String nomeEquipe1;
    private String nomeEquipe2;
    private String campeao;


    public ResultadoDTO(int torneioId, int equipe1Id, int equipe2Id, int placarEquipe1, int placarEquipe2) {
        this.torneioId = torneioId;
        this.equipe1Id = equipe1Id;
        this.equipe2Id = equipe2Id;
        this.placarEquipe1 = placarEquipe1;
        this.placarEquipe2 = placarEquipe2;
    }

    public ResultadoDTO(int id, int torneioId, int equipe1Id, int equipe2Id, int placarEquipe1, int placarEquipe2) {
        this.id = id;
        this.torneioId = torneioId;
        this.equipe1Id = equipe1Id;
        this.equipe2Id = equipe2Id;
        this.placarEquipe1 = placarEquipe1;
        this.placarEquipe2 = placarEquipe2;
    }

    public ResultadoDTO(int id, int torneioId, int equipe1Id, int equipe2Id, int placarEquipe1, int placarEquipe2,
                        String nomeTorneio, String nomeEquipe1, String nomeEquipe2, String campeao) {
        this.id = id;
        this.torneioId = torneioId;
        this.equipe1Id = equipe1Id;
        this.equipe2Id = equipe2Id;
        this.placarEquipe1 = placarEquipe1;
        this.placarEquipe2 = placarEquipe2;
        this.nomeTorneio = nomeTorneio;
        this.nomeEquipe1 = nomeEquipe1;
        this.nomeEquipe2 = nomeEquipe2;
        this.campeao = campeao;
    }

    public int getId() {
        return id;
    }

    public int getTorneioId() {
        return torneioId;
    }

    public int getEquipe1Id() {
        return equipe1Id;
    }

    public int getEquipe2Id() {
        return equipe2Id;
    }

    public int getPlacarEquipe1() {
        return placarEquipe1;
    }

    public int getPlacarEquipe2() {
        return placarEquipe2;
    }

    public String getNomeTorneio() {
        return nomeTorneio;
    }

    public String getNomeEquipe1() {
        return nomeEquipe1;
    }

    public String getNomeEquipe2() {
        return nomeEquipe2;
    }

    public String getCampeao() {
        return campeao;
    }
}