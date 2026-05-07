package br.techgeo.forma;

import br.techgeo.Forma;
import br.techgeo.ponto.Ponto;

public class Cilindro extends Forma implements Volume{
    private double raio;
    private double altura;
    private Ponto ponto;

    public Cilindro(double raio, Ponto ponto, double altura) {
        this.raio = raio;
        this.ponto = ponto;
        this.altura = altura;
    }

    public double calcularArea(){
        double area;
        area = 2 * Math.PI * raio * ( raio + altura);
        return area;
    }

    public double calcularVolume(){
        double volume;
        volume = Math.PI * Math.pow(raio, 2) * altura;
        return volume;
    }

    @Override
    public String toString() {
        return "Cilindro{" +
                "raio=" + raio +
                ", altura=" + altura +
                '}';
    }
}
