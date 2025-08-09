import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // EXERCICIOS FUNDAMENTAIS
        //Escreva um programa que use o comando System.out.println() para exibir a frase
        // Ola undo!" no console
        // Exibir
        // Exercicio 1
        System.out.println("Ola, Mundo!");

        // Exercicio 2
        int numero = 10;
        System.out.println(numero);

        // Exercicio 3 Fazer uma soma
        int a = 5;
        int b = 3;
        System.out.println(a + b);

        // Exercicio 4 Produto de dois numeros
        int num1 = 8;
        int num2 = 7;

        System.out.println(num1 * num2);

        //  Exercicio 5 System.out.println(a + b);
        String nome = "Ana";
        System.out.println("Bem Vindo " + nome);

        // Calcular o dobro
        int multiplicacao = 16;
        System.out.println(2 * multiplicacao);

        // Exercio 7
        double numero1 = 5;
        double numero2 = 3;
        double numero3 = 2;

        // Somar todo mundo e dividir
        // * e / primeiro
        // + e -
        double resultado = (numero1 + numero2 + numero3) / 3;
        System.out.println(resultado);

        // Escrevo coisas
//System.out.printn();

// Leio coisas - Scanner
        Scanner sc = new Scanner(System.in);

        // Perguntar o nome

        System.out.println("Digite a idade:");
// String nome3 = sc.nextLine();
        int minhaIdade = sc.nextInt();
//int perguntar a idade
        System.out.println("Digite a idade:");
        System.out.println();


        // TOMAR DECISOES * ESTRUTURAS CONDICIONAIS
        // Se a pessoa e maior de idade "pode passar"
        // Senao "nao pode passar"
        int idadeVini = 26;
        if (idadeVini > 18) {
            System.out.println("Pode passar!");
        }

// if )
        else {
            System.out.println("Nao pode passar");
        }

        // Crianca, Adulto ou Idoso
        if (idadeVini > 60) {
            System.out.println();

        }


            // Exercicio 1 maioridade
            // Verificador de Maioridade

            // Variavel idade
            // if/else
            // maior ou igual 18

            int idade = 25;

            if (idade >= 18) {
                System.out.println("voce e maior de idade");

            } else {
                System.out.println("voce e menor de idade");
            }

    // Exercicio 2

    System.out.print("digite um numero:");
    int num3 = sc.nextInt();
    if (numero > 0)



    }
}