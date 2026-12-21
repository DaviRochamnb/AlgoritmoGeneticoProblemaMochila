package com.mycompany.problemamochila_algoritmogenetico.Problema;

import java.util.ArrayList;

public class Mochila {
    public ArrayList<Objeto> objetos;
    private int capacidade;

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }
    
    public void addObjeto(Objeto obj){
        this.objetos.add(obj);
    }
    
    public Mochila(int capacidade){
        this.setCapacidade(capacidade);
        this.objetos = new ArrayList<>();
    }
}
