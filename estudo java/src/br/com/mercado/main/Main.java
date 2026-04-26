package br.com.mercado.main; 

import br.com.mercado.model.Atleta;
import br.com.mercado.model.Goleiro;
import br.com.mercado.model.JogadorLinha;
import br.com.mercado.service.Clube; 

public class Main {
    public static void main(String[] args) {
        Clube meuTime = new Clube("Rio de Janeiro FC");

        // Polimorfismo: tratando classes filhas como a classe pai (Atleta)
        Atleta atacante = new JogadorLinha("Carlos", 20, 15);
        Atleta paredao = new Goleiro("Santos", 28, 8);

        meuTime.contratarAtleta(atacante);
        meuTime.contratarAtleta(paredao);

        meuTime.mostrarElenco();
    }
}