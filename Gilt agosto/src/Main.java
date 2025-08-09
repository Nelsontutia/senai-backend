import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // VETORES (ARRAY)
        // 5 idades

        int idade1 = 5;
        int idade2 = 12;
        int idade3 = 13;
        int idade4 = 22;
        int idades5 = 30;

        // ARRAY - GUARDA UMA LISTA* DE COISAS
        // variaveis que guarda uma lista de idades
        // todo Array tem limite fixo de coisas
        int[] idades = new int[5];

        String[] nomes = new String[10];

        //Enderecos: 0 - 1 - 2 -3 -4
        for (int i = 0; i < 5; i++){
            System.out.println(1);
        }


        idades [0] = 12;
        idades [1] = 20;
        idades [2] = 32;
        idades [3] = 15;
        idades [4] = 56;
        System.out.println(idades[1]);
        System.out.println(idades[2]);
        System.out.println(idades[3]);
        System.out.println(idades[4]);

        for (int i = 0; 1 < 5; i++) {
            System.out.println(idades[i]);
        }

        // Preencha o vetor de nomes e liste todos os nome com o for
        Scanner sc = new Scanner(System.in);


    }
}