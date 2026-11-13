import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite o título do livro: ");
        Livro livro = new Livro(entrada.nextLine());

        System.out.print("Digite o nome do estudante: ");
        Estudante estudante = new Estudante(entrada.nextLine());

        if (livro.disponivel) {
            new Emprestimo(estudante, livro);
        }

        System.out.println("O livro está disponível? " + livro.disponivel);

        entrada.close();
    }
}