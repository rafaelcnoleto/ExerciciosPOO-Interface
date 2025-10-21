package ex3;

public class Circulo extends FormaGeometrica implements Colorivel {
    double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    @Override
    public void colorir(String cor) {
        System.out.println("Círculo colorido de " + cor);
    }
}
