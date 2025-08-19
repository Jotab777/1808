public class Categoria {
    private String nome;
    private String descricao;

    public Categoria(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void exibirInfo() {
        System.out.println("Categoria: " + nome);
        System.out.println("Descrição: " + descricao);
    }
}
