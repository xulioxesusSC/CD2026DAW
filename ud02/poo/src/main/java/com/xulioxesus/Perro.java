package com.xulioxesus;

public class Perro extends Animal {

    public Perro(String esp) {
        super(esp);
    }

    String nome;
    
    void ladrar() {
        System.out.println("El perro ladra.");
    }

    public void morrer() {
        super.toString();
        System.out.println("morro como un can...");
    }
}
