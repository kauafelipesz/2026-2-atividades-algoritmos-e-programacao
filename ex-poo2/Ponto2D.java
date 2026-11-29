public class Ponto2D {
    private double x;
    private double y;

    // (a) Construtores sobrecarregados
    public Ponto2D() {
        this(0, 0);
    }

    public Ponto2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Ponto2D(Ponto2D outro) {
        this(outro.x, outro.y);
    }

    // (b) Assessores
    public double getX() { return x; }
    public double getY() { return y; }
    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }

    // (c) Movimentação sobrecarregada
    public void mover() {
        this.x = 0;
        this.y = 0;
    }

    public void mover(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void mover(Ponto2D outro) {
        this.x = outro.x;
        this.y = outro.y;
    }

    // (d) Representação em String
    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }

    // (e) Distância até outro ponto
    public double distancia(Ponto2D outro) {
        double dx = this.x - outro.x;
        double dy = this.y - outro.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    // (f) Clone
    public Ponto2D clonar() {
        return new Ponto2D(this);
    }
}