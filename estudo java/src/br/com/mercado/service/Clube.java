package br.com.mercado.service;

import br.com.mercado.model.Atleta;
import java.util.ArrayList;
import java.util.List;

public class Clube {
    private String nome;
    private List<Atleta> elenco;

    public Clube(String nome) {
        this.nome = nome;
        this.elenco = new ArrayList<>();
    }

    public void contratarAtleta(Atleta atleta) {
        elenco.add(atleta);
        System.out.println(atleta.getNome() + " contratado!");
    }

    public void mostrarElenco() {
        System.out.println("\n--- Elenco: " + this.nome + " ---");
        for (Atleta a : elenco) {
            System.out.println(a.getNome() + " - R$ " + a.getValorMercado());
        }
    }
}