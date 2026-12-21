package com.mycompany.problemamochila_algoritmogenetico.Solucao;
import com.mycompany.problemamochila_algoritmogenetico.Problema.Cromossomo;
import com.mycompany.problemamochila_algoritmogenetico.Problema.Mochila;
import com.mycompany.problemamochila_algoritmogenetico.Problema.Populacao;
import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

public class AlgoritmoGenetico {
    private int totalGeracoes;
    private Populacao populacao;
    private double tx_rep;
    private double tx_mut;
    private Mochila mochila;
    private ArrayList<Cromossomo> pares;
    private ThreadLocalRandom random;

    public AlgoritmoGenetico(int totalGeracoes, double tx_rep, double tx_mut, Mochila mochila, int tamanhoPopulacao) {
        this.totalGeracoes = totalGeracoes;
        this.tx_rep = tx_rep;
        this.tx_mut = tx_mut;
        this.mochila = mochila;
        this.populacao = new Populacao(mochila, tamanhoPopulacao);
        this.pares = new ArrayList<>();
        this.random = ThreadLocalRandom.current();
    }
    
    public void executa_algoritmo(){
        this.criaPopulacaoInicial();
        this.populacao.printaCromossomos();
        this.populacao.calculaFitness();
        this.populacao.printaCromossomos();
        for(int i = 2; i <= totalGeracoes; i++){
            executaReproducao(i);
            this.populacao.calculaFitness();
            this.populacao.printaCromossomos();
            executaMutacao();
            executaDizimacao();
            this.populacao.calculaFitness();
            this.populacao.printaCromossomos();
        }
    }
    
    public void criaPopulacaoInicial(){
        int tamanho = this.mochila.objetos.size();
        for(int i = 0; i < this.populacao.getTamanhoPopulacao(); i++){
            Cromossomo crom = new Cromossomo(i + 1, 1);
            int[] genes = new int[tamanho];
            for(int j = 0; j < tamanho; j++){
                genes[j] = this.random.nextInt(2);
            }
            crom.setGenes(genes);
            this.populacao.addCromossomo(crom);
        }
    }
    public void executaReproducao(int geracao){
        this.pares.clear();
        selecionaGenes();
        cruzaGenesSelecionados(geracao);
        for(int i = 0; i < this.pares.size(); i++){
            this.populacao.addCromossomo(this.pares.get(i));
        }
    }
    
    public void executaMutacao(){
        double vaiTerMutacao = Math.random();
        int numeroSorteado = this.random.nextInt(0, this.populacao.cromossomos.size());
        if(vaiTerMutacao <= this.tx_mut){
            System.out.println("Executando mutacao:");
            System.out.print("Cromossomo antes da mutacao: ");
            Cromossomo cromossomo = this.populacao.cromossomos.get(numeroSorteado);
            
            System.out.print("X" + cromossomo.retornaIdFormatado() + ":  [");
            for(int j = 0; j < mochila.objetos.size(); j++){
                System.out.print(cromossomo.getGenes()[j] + " ");
            }
            System.out.println("]");
            int geneSorteado = this.random.nextInt(0, this.mochila.objetos.size());
            if(cromossomo.genes[geneSorteado] == 0 ){
                cromossomo.genes[geneSorteado] = 1;
            } else {
                cromossomo.genes[geneSorteado] = 0;
            }
            System.out.print("Cromossomo depois da mutacao: ");
            System.out.print("X" + cromossomo.retornaIdFormatado() + ":  [");
            for(int j = 0; j < mochila.objetos.size(); j++){
                System.out.print(cromossomo.getGenes()[j] + " ");
            }
            System.out.println("]");
            this.populacao.calculaFitness();
            this.populacao.printaCromossomos();
        }
    }
    
    public void executaDizimacao(){
        while(this.populacao.cromossomos.size() > this.populacao.getTamanhoPopulacao()){
            for(int i = 0; i < this.populacao.cromossomos.size(); i++){
                if(this.populacao.cromossomos.get(i).getValor_fitness() > this.mochila.getCapacidade()){
                    this.populacao.cromossomos.remove(i);
                }
            }
            if(this.populacao.cromossomos.size() > this.populacao.getTamanhoPopulacao()){
                this.populacao.cromossomos.removeLast();
            }
        }
    }
    
    public void selecionaGenes(){
        int quantidade = (int) Math.round(this.populacao.getTamanhoPopulacao() * this.tx_rep);
        quantidade -= quantidade % 2;
        
        while(this.pares.size() < quantidade){
            double numeroAleatorio = Math.random();
            double auxiliar = 0;
            for(int i = 0; i < this.populacao.cromossomos.size(); i++){
                Cromossomo cromossomo = this.populacao.cromossomos.get(i);
                if(numeroAleatorio <= auxiliar + cromossomo.getProporcao()){
                    this.pares.add(cromossomo);
                    this.populacao.cromossomos.remove(i);
                    break;
                }
                auxiliar += cromossomo.getProporcao();
            }    
        }
    }
    
    public void cruzaGenesSelecionados(int geracao){
        for(int i = 0; i < this.pares.size(); i++){
            Cromossomo cromossomoAtual = this.pares.get(i);
            int[] genes1 = cromossomoAtual.getGenes().clone();
            i++;
            Cromossomo cromossomoPar = this.pares.get(i);
            int[] genes2 = cromossomoPar.getGenes().clone();
            int posicao = this.random.nextInt(0, this.mochila.objetos.size());
            
            for(int j = 0; j <= posicao; j++){
                int aux = 0;
                aux = genes1[j];
                genes1[j] = genes2[j];
                genes2[j] = aux;
            }
            Cromossomo novoCromossomo = new Cromossomo(i, geracao);
            Cromossomo novoCromossomo2 = new Cromossomo (i + 1, geracao);
            novoCromossomo.setGenes(genes1);
            novoCromossomo2.setGenes(genes2);
            
            this.populacao.addCromossomo(novoCromossomo);
            this.populacao.addCromossomo(novoCromossomo2);
        }
    }
}