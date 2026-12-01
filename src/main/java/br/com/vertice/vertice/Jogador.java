
package br.com.vertice.vertice;

public class Jogador {
 private int id;
 private String nome;
 private String nomeEquipe;
 private int equipeId;

    public Jogador(int id, String nome, int equipeId) {
            
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome invalido");
        }
        if(equipeId < 0 || equipeId == 0){
            throw new IllegalArgumentException("Id de equipe invalido");
        }
        if(id < 0 || id == 0){
            throw new IllegalArgumentException("Id invalido");
        }
        
        this.id = id;
        this.nome = nome;
        this.equipeId = equipeId;
    }

    public Jogador(String nome, int equipeId) {
        
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome invalido");
        }
        if(equipeId < 0 || equipeId == 0){
            throw new IllegalArgumentException("Id de equipe invalido");
        }
       
        this.nome = nome;
        this.equipeId = equipeId;
    }
    public Jogador(String nome, int id ,  String nomeEquipe, int equipeId) {
        
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome invalido");
        }
        if(nomeEquipe == null || nomeEquipe.isBlank()){
            throw new IllegalArgumentException("Nome de equipe invalido");
        }
        if(equipeId < 0 || equipeId == 0){
            throw new IllegalArgumentException("Id de equipe invalido");
        }
        if(id < 0 || id == 0){
            throw new IllegalArgumentException("Id de jogador invalido");
        }
       
        this.nome = nome;
        this.nomeEquipe = nomeEquipe;
        this.equipeId = equipeId;
        this.id = id;
    }

    public String getNomeEquipe() {
        return nomeEquipe;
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
    
    
 
 
}
