import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        // 5 idades
        int idade1 = 5;
        int idade2 = 12;
        int idade3 = 13;
        int idade4 = 22;
        int idade5 = 30;

        // ARRAY - GUARDA UMA LISTA* DE COISAS
        // Variavel que guarda uma lista de idades
        // Todo Array tem um limite fixo de coisas
        int[] idades = new int[15];
        String[] nomes = new String[10];

        // Endereços: 0 - 1 - 2 - 3 - 4

        idades[0] = 12;
        idades[1] = 20;
        idades[2] = 32;
        idades[3] = 15;
        idades[4] = 56;

        System.out.println(idades[0]);
        System.out.println(idades[1]);
        System.out.println(idades[2]);
        System.out.println(idades[3]);
        System.out.println(idades[4]);

        // 0, 1, 2, 3, 4
//        for (int i = 0; i < idades.length; i++) {
//            System.out.println(idades[i]);
//        }

        // Preencha o vetor de nomes e liste todos os nomes com o for
        nomes[0] = "Vini";
        nomes[1] = "Vini";
        nomes[2] = "Vini";
        nomes[3] = "Vini";
        nomes[4] = "Vini";
        nomes[5] = "Vini";
        nomes[6] = "Vini";
        nomes[7] = "Vini";

        Scanner sc = new Scanner(System.in);
//
//        for (int i = 0; i < nomes.length; i++) {
//            nomes[i] = sc.nextLine();
//        }


        // EXERCICIO - 1

        int[] idades2 = new int[5];

        idades2[0] = 10;
        idades2[1] = 20;
        idades2[2] = 30;
        idades2[3] = 40;
        idades2[4] = 50;

        for (int i = 0; i < idades2.length; i++) {
            System.out.println(idades2[i]);
        }

        // Exercicio 2
        //criar vetor
        int[] exer2 = new int[10];

        for(int i=0; i<exer2.length; i++){
            System.out.print("Digite numeros: ");
            exer2[i] = sc.nextInt();
        }

        for(int i=0; i<exer2.length; i++){
            System.out.println("Numero: " +  exer2[i]);
        }

    }
}