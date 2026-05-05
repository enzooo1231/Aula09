package br.techgeo.ponto;

public class Ponto {
    private int coordenadaX;
    private int coordenadaY;

    public Ponto(int cordenadaX, int cordenadaY) {
        this.coordenadaX = cordenadaX;
        this.coordenadaY = cordenadaY;
    }

    public int getcoordenadaX() {
        return coordenadaX;
    }

    public void setcoordenadaX(int cordenadaX) {
        this.coordenadaX = cordenadaX;
    }

    public int getcoordenadaY() {
        return coordenadaY;
    }

    public void setcoordenadaY(int cordenadaY) {
        coordenadaY = cordenadaY;
    }

    @Override
    public String toString() {
        return "("+ coordenadaX + ", " + coordenadaY + ")";
    }
}
