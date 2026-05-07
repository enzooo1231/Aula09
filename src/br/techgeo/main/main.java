package br.techgeo.main;

import br.techgeo.Forma;
import br.techgeo.forma.Cilindro;
import br.techgeo.forma.Circulo;
import br.techgeo.forma.Volume;
import br.techgeo.ponto.Ponto;

import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {

        List <Forma> lista = new ArrayList<>();

        lista.add(new Circulo(2, new Ponto(2, 2)));
        lista.add(new Cilindro(3,  new Ponto(3, 3), 3));
        lista.add(new Circulo(2, new Ponto(2, 2)));
        lista.add(new Cilindro(3,  new Ponto(3, 3), 3));

        imprimir(lista);



    }

    private static void imprimir(List<Forma> lista) {

        for (Forma list : lista){
            System.out.println(list);
            System.out.println("area: " +list.calcularArea());
            System.out.println();
        }

        if (lista instanceof Volume volume ){
            System.out.println("Volume: " +volume.calcularVolume());
        }

    }

}
