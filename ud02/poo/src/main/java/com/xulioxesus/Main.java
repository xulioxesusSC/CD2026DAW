package com.xulioxesus;

public class Main {

    public static void matar(Animal a){
        a.morrer();
    }
    public static void main(String[] args) {
        Animal.imprimirCatalogo();
        Animal.contador++;
    }
}