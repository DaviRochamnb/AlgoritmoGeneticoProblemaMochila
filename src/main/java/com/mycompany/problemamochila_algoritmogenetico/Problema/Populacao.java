package com.mycompany.problemamochila_algoritmogenetico.Problema;

import java.util.ArrayList;
import java.util.Comparator;

public class Populacao {
    public ArrayList<Cromossomo> cromossomos;
    private Mochila mochila;
    private int tamanhoPopulacao;
    public int pesoTotal;
    
    public Populacao(Mochila mochila, int tamanhoPopulacao){
        this.cromossomos = new ArrayList<>();
        this.mochila = mochila;
        this.tamanhoPopulacao = tamanhoPopulacao;
    }

    public int getTamanhoPopulacao() {
        return tamanhoPopulacao;
    }

    public void setTamanhoPopulacao(int tamanhoPopulacao) {
        this.tamanhoPopulacao = tamanhoPopulacao;
    }
    
    public void addCromossomo(Cromossomo cromossomo){
        this.cromossomos.add(cromossomo);
    }
    
    public void calculaFitness(){
        this.pesoTotal = 0;
        for(int i = 0; i < this.cromossomos.size(); i++){
            int pesoObjeto = 0;
            Cromossomo cromossomoAtual = cromossomos.get(i);
            int[] genes = cromossomoAtual.getGenes();
            for(int j = 0; j < mochila.objetos.size(); j++){
                if(genes[j] == 1){
                    pesoObjeto += mochila.objetos.get(j).getPeso();
                }
            }
            cromossomoAtual.setValor_fitness(pesoObjeto);
            this.pesoTotal += pesoObjeto;
        }
        for(int i = 0; i < this.cromossomos.size(); i++){
            double proporcao = 0;
            Cromossomo cromossomoAtual = cromossomos.get(i);
            int valor_fitness = cromossomoAtual.getValor_fitness();
            proporcao = (double) valor_fitness / this.pesoTotal;
            cromossomoAtual.setProporcao(proporcao);
        }
        this.reorganizaPopulacao();
    }
    
    public void reorganizaPopulacao(){
        this.cromossomos.sort(Comparator.comparing((Cromossomo crom) -> crom.getValor_fitness()).reversed());
    }
    
    public void printaCromossomos(){
        System.out.println("Mostrando populacao:");
        for(int i = 0; i < this.cromossomos.size(); i ++){
            Cromossomo cromossomo = this.cromossomos.get(i);
            System.out.print("X" + cromossomo.retornaIdFormatado() + ":  [");
            for(int j = 0; j < mochila.objetos.size(); j++){
                System.out.print(cromossomo.getGenes()[j] + " ");
            }
            System.out.print("] ");
            System.out.println("Valor Fitness: " + cromossomo.getValor_fitness() + " Proporcao: " + cromossomo.getProporcao());
        }
    }
}
