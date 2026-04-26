package br.com.mercado.model;

public class JogadorLinha extends Atleta {
    private int gols;

    public JogadorLinha(String nome, int idade, int gols) {
        super(nome, idade);
        this.gols = gols;
        calcularValorMercado();
    }

    @Override
    public void calcularValorMercado() {
        this.valorMercado = gols * 500000.0;
    }
}