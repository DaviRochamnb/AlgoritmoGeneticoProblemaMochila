package com.mycompany.problemamochila_algoritmogenetico.Problema;
public class Cromossomo {
    private int id;
    private int id_geracao;
    public int[] genes;
    private int valor_fitness;
    private double proporcao;

    public Cromossomo(int id, int id_geracao) {
        this.id = id;
        this.id_geracao = id_geracao;
    }

    public int[] getGenes() {
        return genes;
    }

    public void setGenes(int[] genes) {
        this.genes = genes;
    }

    public double getProporcao() {
        return proporcao;
    }

    public void setProporcao(double proporcao) {
        this.proporcao = proporcao;
    }

    public int getValor_fitness() {
        return valor_fitness;
    }

    public void setValor_fitness(int valor_fitness) {
        this.valor_fitness = valor_fitness;
    }
    
    public String retornaIdFormatado(){
        return(this.id + "," + this.id_geracao);
    }
}