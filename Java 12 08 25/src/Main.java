
public class Main {
    // STATIC - NÃO USA PROGRAMAÇÃO ORIENTADA A OBJETOS
    public static void main(String[] args) {
        // Produto -
        // tamanho, preco, cor, unidade, marca, nome
        // TIPO NOME = new TIPO();
        Produto prod1 = new Produto("Monitor", 800, "Dell", 80);
        //            Instanciar a Classe
        prod1.mostrarInformacoes();
        Produto prod2 = new Produto("Notebook", 2500, "Dell", 40);
        prod2.mostrarInformacoes();


        Carro carro1 = new Carro();
        carro1.marca = "Civic";
        carro1.preco = 110000.00;
        carro1.marca = "Honda";
        carro1.mostrarInformacoes();

        //Utilizo o construtor com titulo, artista e duracao
        Musica musica1 = new Musica("I Love you", "Rogerio",350);
        System.out.println(musica1);
    }
}

