public class Livro {
    private String titulo;
    private Autor autor;
    private Categoria categoria;

    public Livro(String titulo, Autor autor, Categoria categoria) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
    }

    public void exibirInfoCompleta() {
        System.out.println("=== Livro ===");
        System.out.println("Título: " + titulo);
        autor.exibirInfo();
        categoria.exibirInfo();
        System.out.println();
    }
}
