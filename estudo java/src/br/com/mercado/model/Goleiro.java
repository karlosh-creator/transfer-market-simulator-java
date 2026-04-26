package br.com.mercado.model;

public class Goleiro extends Atleta {
    private int cleanSheets;

    public Goleiro(String nome, int idade, int cleanSheets) {
        super(nome, idade);
        this.cleanSheets = cleanSheets;
        calcularValorMercado();
    }

    @Override
    public void calcularValorMercado() {
        this.valorMercado = cleanSheets * 800000.0;
    }
 
    
}
