package br.com.routevision.model;

public abstract class Sensor {

    protected String nome;

    public Sensor(String nome) {
        this.nome = nome;
    }

    public abstract Integer coletarDados();

    public String getNome() {
        return nome;
    }
}