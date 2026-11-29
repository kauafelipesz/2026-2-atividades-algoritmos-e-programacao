public class Circulo {
    private double raio;
    private Ponto2D centro;

    // (a) Raio e centro (cópia defensiva para não compartilhar referência)
    public Circulo(double raio, Ponto2D centro) {
        this.raio = raio;
        this.centro = new Ponto2D(centro);
    }

    // (b) Apenas raio, centro na origem
    public Circulo(double raio) {
        this(raio, new Ponto2D());
    }

    // (c) Acesso ao raio
    public double getRaio() { return raio; }

    public void setRaio(double raio) {
        if (raio >= 0) {
            this.raio = raio;
        }
    }

    public Ponto2D getCentro() { return centro.clonar(); }

    // (d) Inflar e desinflar
    public void inflar() {
        raio += 1;
    }

    public void desinflar() {
        if (raio >= 1) {
            raio -= 1;
        } else {
            raio = 0; // evita raio negativo
        }
    }

    // (e) Mover sobrecarregado
    public void mover() {
        centro.mover();
    }

    public void mover(double x, double y) {
        centro.mover(x, y);
    }

    public void mover(Ponto2D ponto) {
        centro.mover(ponto);
    }

    // (f) Área
    public double area() {
        return Math.PI * raio * raio;
    }

    @Override
    public String toString() {
        return "Círculo[centro=" + centro + ", raio=" + raio + "]";
    }
}