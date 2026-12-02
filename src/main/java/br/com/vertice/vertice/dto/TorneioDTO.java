/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.vertice.vertice.dto;

/**
 *
 * @author samuelborges
 */
public class TorneioDTO {
    private String nomeTorneio;
    private int id;

    public String getNomeTorneio() {
        return nomeTorneio;
    }

       public int getId() {
        return id;
    }


    public TorneioDTO(String nomeTorneio) {
        this.nomeTorneio = nomeTorneio;
    }
    public TorneioDTO(String nomeTorneio, int id) {
        this.nomeTorneio = nomeTorneio;
        this.id = id;
    }
    
    @Override
    public String toString() { 
    return nomeTorneio;
    }
}
