package br.com.vertice.vertice;

public class Inscricao {
    private int id;
    private int equipeId;
    private int torneioId;
    private String nomeEquipe;
    private String nomeTorneio;

    public Inscricao(int equipeId, int torneioId) {
        
        if(equipeId < 0 || equipeId == 0){
            throw new IllegalArgumentException("Id de equipe invalido");
        }
        if(torneioId < 0 || torneioId == 0){
            throw new IllegalArgumentException("Id de torneio invalido");
        }
       
        this.equipeId = equipeId;
        this.torneioId = torneioId;
    }

    public Inscricao(int id, int equipeId, int torneioId) {
            
        if(equipeId < 0 || equipeId == 0){
            throw new IllegalArgumentException("Id de equipe invalido");
        }
        if(torneioId < 0 || torneioId == 0){
            throw new IllegalArgumentException("Id de torneio invalido");
        }
        if(id < 0 || id == 0){
            throw new IllegalArgumentException("Id invalido");
        }
        
        this.id = id;
        this.equipeId = equipeId;
        this.torneioId = torneioId;
    }
    
    public Inscricao(int id, int equipeId, int torneioId, String nomeEquipe, String nomeTorneio) {
        
        if(equipeId < 0 || equipeId == 0){
            throw new IllegalArgumentException("Id de equipe invalido");
        }
        if(torneioId < 0 || torneioId == 0){
            throw new IllegalArgumentException("Id de torneio invalido");
        }
        if(id < 0 || id == 0){
            throw new IllegalArgumentException("Id invalido");
        }
       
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