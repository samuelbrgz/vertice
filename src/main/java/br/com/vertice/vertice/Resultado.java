package br.com.vertice.vertice;

public class Resultado {
    private int id;
    private int torneioId;
    private int equipe1Id;
    private int equipe2Id;
    private int placarEquipe1;
    private int placarEquipe2;

    // Tela
    private String nomeTorneio;
    private String nomeEquipe1;
    private String nomeEquipe2;

    // Cadastro
    public Resultado(int torneioId, int equipe1Id, int equipe2Id, int placarEquipe1, int placarEquipe2) {
        validar(torneioId, equipe1Id, equipe2Id, placarEquipe1, placarEquipe2);

        this.torneioId = torneioId;
        this.equipe1Id = equipe1Id;
        this.equipe2Id = equipe2Id;
        this.placarEquipe1 = placarEquipe1;
        this.placarEquipe2 = placarEquipe2;
    }

    // Edição
    public Resultado(int id, int torneioId, int equipe1Id, int equipe2Id, int placarEquipe1, int placarEquipe2) {
        this(torneioId, equipe1Id, equipe2Id, placarEquipe1, placarEquipe2);

        if(id <= 0){
            throw new IllegalArgumentException("Id invalido");
        }
        this.id = id;
    }

    // Listagem
    public Resultado(int id, int torneioId, int equipe1Id, int equipe2Id, int placarEquipe1, int placarEquipe2,
                     String nomeTorneio, String nomeEquipe1, String nomeEquipe2) {
        this(id, torneioId, equipe1Id, equipe2Id, placarEquipe1, placarEquipe2);

        this.nomeTorneio = nomeTorneio;
        this.nomeEquipe1 = nomeEquipe1;
        this.nomeEquipe2 = nomeEquipe2;
    }

    private void validar(int torneioId, int equipe1Id, int equipe2Id, int placarEquipe1, int placarEquipe2){
        if(torneioId <= 0){
            throw new IllegalArgumentException("Torneio invalido");
        }
        if(equipe1Id <= 0 || equipe2Id <= 0){
            throw new IllegalArgumentException("Equipe(s) invalida(s)");
        }
        if(equipe1Id == equipe2Id){
            throw new IllegalArgumentException("Uma equipe nao pode jogar contra ela mesma");
        }
        if(placarEquipe1 < 0 || placarEquipe2 < 0){
            throw new IllegalArgumentException("O placar nao pode ser negativo");
        }
        if(placarEquipe1 == placarEquipe2){
            throw new IllegalArgumentException("A final nao pode terminar empatada");
        }
    }

   
    public int getCampeaoId() {
        if(placarEquipe1 > placarEquipe2){
            return equipe1Id;
        }
        return equipe2Id;
    }

    public String getCampeao() {
        if(placarEquipe1 > placarEquipe2){
            return nomeEquipe1;
        }
        return nomeEquipe2;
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
}