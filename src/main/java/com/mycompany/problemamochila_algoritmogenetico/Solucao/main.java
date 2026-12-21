package com.mycompany.problemamochila_algoritmogenetico.Solucao;

import com.mycompany.problemamochila_algoritmogenetico.Problema.Mochila;
import com.mycompany.problemamochila_algoritmogenetico.Problema.Objeto;

public class main {
    public static void main(String[] args){
        Mochila mochila = new Mochila(3000);
        Objeto obj1 = new Objeto(1, 400);
        Objeto obj2 = new Objeto(2, 500);
        Objeto obj3 = new Objeto(3, 700);
        Objeto obj4 = new Objeto(4, 900);
        Objeto obj5 = new Objeto(5, 600);
        Objeto obj6 = new Objeto(6, 100);
        Objeto obj7 = new Objeto(7, 600);
        Objeto obj8 = new Objeto(8, 1000);
        
        mochila.addObjeto(obj1);
        mochila.addObjeto(obj2);
        mochila.addObjeto(obj3);
        mochila.addObjeto(obj4);
        mochila.addObjeto(obj5);
        mochila.addObjeto(obj6);
        mochila.addObjeto(obj7);
        mochila.addObjeto(obj8);
        
        AlgoritmoGenetico alg = new AlgoritmoGenetico(3, 1, 0.05, mochila, 10);
        alg.executa_algoritmo();
    }
}
