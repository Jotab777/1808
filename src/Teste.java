public class Teste {
    public static void main(String[] args) {
        Autor autor1 = new Autor("João Silva", "joao@email.com");
        Autor autor2 = new Autor("Maria Oliveira", "maria@email.com");

        Categoria categoria1 = new Categoria("Tecnologia", "Livros sobre tecnologia e programação");
        Categoria categoria2 = new Categoria("Ficção", "Livros de ficção científica e fantasia");

        Livro livro1 = new Livro("Java para Iniciantes", autor1, categoria1);
        Livro livro2 = new Livro("O Universo em Fantasia", autor2, categoria2);

        livro1.exibirInfoCompleta();
        livro2.exibirInfoCompleta();
    }
}
