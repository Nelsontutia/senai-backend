// public class NOME {}
public class Produto {
    // 1. Atributo
    // public TIPO NOME;
    // tamanho, preco, cor, unidade, marca, nome
    public String nome;
    public double tamanho;
    public double preco;
    public String cor;
    public int unidade;
    public String marca;

    // 2. Método
    // Metodo Construtor
    //
    public Produto(String nome, double preco, String marca, double tamanho) {
        this.nome = nome;
        this.preco = preco;
        this.marca = marca;
        this.tamanho = tamanho;
    }

    // Mostra informações do Produto
    // public static void mostrarInformacoes() {}
    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Preco: " + preco);
        System.out.println("Marca: " + marca);
    }

}
