public class Plano {
    private static final int LIMITE_MAX = 12;
    private static final int LIMITE_MIN = 5;

    public static void mostrar(Ponto2D p, Circulo c) {
        tabela(p, c);
        System.out.println();
        desenhar(p, c);
    }

    private static void tabela(Ponto2D p, Circulo c) {
        Ponto2D cen = c.getCentro();
        String linha = "+----------+----------+----------+----------+------------+";
        System.out.println(linha);
        System.out.printf("| %-8s | %8s | %8s | %8s | %10s |%n", "Objeto", "X", "Y", "Raio", "Área");
        System.out.println(linha);
        System.out.printf("| %-8s | %8.2f | %8.2f | %8s | %10s |%n",
                "Ponto", p.getX(), p.getY(), "-", "-");
        System.out.printf("| %-8s | %8.2f | %8.2f | %8.2f | %10.2f |%n",
                "Círculo", cen.getX(), cen.getY(), c.getRaio(), c.area());
        System.out.println(linha);
    }

    private static void desenhar(Ponto2D p, Circulo c) {
        Ponto2D cen = c.getCentro();
        double r = c.getRaio();

        double extensao = Math.max(
                Math.max(Math.abs(p.getX()), Math.abs(p.getY())),
                Math.max(Math.abs(cen.getX()), Math.abs(cen.getY())) + r);
        int L = (int) Math.min(LIMITE_MAX, Math.max(LIMITE_MIN, Math.ceil(extensao)));

        for (int y = L; y >= -L; y--) {
            StringBuilder sb = new StringBuilder(String.format("%4d ", y));
            for (int x = -L; x <= L; x++) {
                sb.append(' ').append(simbolo(x, y, p, cen, r)).append(' ');
            }
            System.out.println(sb);
        }

        StringBuilder eixo = new StringBuilder("     ");
        for (int x = -L; x <= L; x++) {
            eixo.append(String.format("%3d", x));
        }
        System.out.println(eixo);

        System.out.println();
        System.out.println("Legenda: P = ponto | C = centro do círculo | o = borda | + = origem");
        if (extensao > L) {
            System.out.println("Aviso: parte da figura está fora da área exibida (-" + L + " a " + L + ").");
        }
    }

    private static char simbolo(int x, int y, Ponto2D p, Ponto2D cen, double r) {
        if (Math.round(p.getX()) == x && Math.round(p.getY()) == y) return 'P';
        if (Math.round(cen.getX()) == x && Math.round(cen.getY()) == y) return 'C';

        double dist = Math.hypot(x - cen.getX(), y - cen.getY());
        if (Math.abs(dist - r) < 0.5) return 'o';

        if (x == 0 && y == 0) return '+';
        if (y == 0) return '-';
        if (x == 0) return '|';
        return '.';
    }
}