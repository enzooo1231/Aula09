package br.techgeo.forma;

import br.techgeo.Forma;
import br.techgeo.ponto.Ponto;

public class Circulo extends Forma  {

    private double raio;
    private Ponto ponto;

    public Circulo(double raio, Ponto ponto) {
        this.raio = raio;
        this.ponto = ponto;
    }


    public Ponto getPonto() {
        return ponto;
    }

    public void setPonto(Ponto ponto) {
        this.ponto = ponto;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    @Override
    public String toString() {
        return "Raio: " + raio + "Ponto:" + ponto.toString();
    }

    public double calcularArea(){
        double area;

        return area = Math.PI * Math.pow(raio, 2);
    }
}
