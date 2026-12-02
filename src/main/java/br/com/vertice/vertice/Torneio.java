/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.vertice.vertice;

/**
 *
 * @author samuelborges
 */
public class Torneio {
    private String nome;
    private int id;

    public Torneio(String nome, int id){
        
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome invalido");
        }
       
        if(id < 0 || id == 0){
            throw new IllegalArgumentException("Id invalido");
        }

        
        
        this.nome = nome;
        this.id = id;
    }
    public Torneio(String nome){
        
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome invalido");
        }
        
        this.nome = nome;
        this.id = 0;
 
    }

    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }
}
