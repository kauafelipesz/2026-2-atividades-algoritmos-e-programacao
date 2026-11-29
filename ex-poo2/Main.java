import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static Ponto2D ponto = new Ponto2D();
    private static Circulo circulo = new Circulo(1.0);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("--- Ponto2D ---");
            System.out.println("1  - Criar ponto (x, y)");
            System.out.println("2  - Mover ponto para (x, y)");
            System.out.println("3  - Mover ponto para a origem");
            System.out.println("4  - Mostrar ponto");
            System.out.println("5  - Distância até outro ponto");
            System.out.println("6  - Clonar ponto");
            System.out.println("--- Círculo ---");
            System.out.println("7  - Criar círculo (raio, centro)");
            System.out.println("8  - Inflar");
            System.out.println("9  - Desinflar");
            System.out.println("10 - Mover círculo para (x, y)");
            System.out.println("11 - Mover círculo para a origem");
            System.out.println("12 - Mover círculo para o ponto atual");
            System.out.println("13 - Mostrar círculo e área");
            System.out.println("14 - Ver tabela e plano cartesiano");
            System.out.println("0  - Sair");
            System.out.print("Opção: ");
            opcao = lerInt();

            switch (opcao) {
                case 1:
                    ponto = new Ponto2D(lerDouble("x"), lerDouble("y"));
                    System.out.println("Ponto criado: " + ponto);
                    break;
                case 2:
                    ponto.mover(lerDouble("x"), lerDouble("y"));
                    System.out.println("Ponto: " + ponto);
                    break;
                case 3:
                    ponto.mover();
                    System.out.println("Ponto: " + ponto);
                    break;
                case 4:
                    System.out.println("Ponto: " + ponto);
                    break;
                case 5:
                    System.out.println("Informe o outro ponto:");
                    Ponto2D outro = new Ponto2D(lerDouble("x"), lerDouble("y"));
                    System.out.printf("Distância: %.4f%n", ponto.distancia(outro));
                    break;
                case 6:
                    Ponto2D copia = ponto.clonar();
                    System.out.println("Clone criado: " + copia);
                    break;
                case 7:
                    double r = lerDouble("raio");
                    System.out.println("Centro do círculo:");
                    Ponto2D c = new Ponto2D(lerDouble("x"), lerDouble("y"));
                    circulo = new Circulo(r, c);
                    System.out.println(circulo);
                    break;
                case 8:
                    circulo.inflar();
                    System.out.println(circulo);
                    break;
                case 9:
                    circulo.desinflar();
                    System.out.println(circulo);
                    break;
                case 10:
                    circulo.mover(lerDouble("x"), lerDouble("y"));
                    System.out.println(circulo);
                    break;
                case 11:
                    circulo.mover();
                    System.out.println(circulo);
                    break;
                case 12:
                    circulo.mover(ponto);
                    System.out.println(circulo);
                    break;
                case 13:
                    System.out.println(circulo);
                    System.out.printf("Área: %.4f%n", circulo.area());
                    break;
                case 14:
                    Plano.mostrar(ponto, circulo);
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static int lerInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static double lerDouble(String nome) {
        while (true) {
            System.out.print(nome + ": ");
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido, tente novamente.");
            }
        }
    }
}