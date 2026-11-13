
class Livro {
    String titulo;
    boolean disponivel = true;

    Livro(String titulo) {
        this.titulo = titulo;
    }
}

class Estudante {
    String nome;

    Estudante(String nome) {
        this.nome = nome;
    }
}

class Emprestimo {
    Emprestimo(Estudante estudante, Livro livro) {
        livro.disponivel = false;
        System.out.println(estudante.nome + " pegou o livro \"" + livro.titulo + "\".");
    }
}