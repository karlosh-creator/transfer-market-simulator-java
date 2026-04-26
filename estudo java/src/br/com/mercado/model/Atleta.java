package br.com.mercado.model;

public abstract class Atleta {
    private String nome;
    private int idade;
    protected double valorMercado;

    public Atleta(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public int getIdade() { 
    return idade; 
}

    public abstract void calcularValorMercado();

    public String getNome() { return nome; }
    public double getValorMercado() { return valorMercado; }
}