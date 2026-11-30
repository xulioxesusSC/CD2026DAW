package com.xulioxesus;

public class Animal {
    
    private String especie;
    public static int contador = 0;

    public Animal(String esp){
        this.especie = esp;
        this.contador++;
    }

    public void setEspecie(String especie){
        this.especie = especie;
    }

    public String getEspecie(){
        return this.especie;
    }

    public void comer() {
        System.out.println("Este animal come.");
    }

    public void morrer() {
        System.out.println("morro...");
    }

    public static void imprimirCatalogo(){
        System.out.println("Mamíferos");
        System.out.println("Reptiles");
    }
}