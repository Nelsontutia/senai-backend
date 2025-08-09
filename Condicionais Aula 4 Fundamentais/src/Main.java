import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

// Digite numero inteiro , ver se par ou impar
// Usa if e operador %

// Numero dentro de intervalo
// Pergunte i, numero e diga se estre entre 10 e 20(inclusive)




        Scanner entrada = new Scanner(System.in);
    int num = 5;
    if(num > 10 &&  num < 20){
        System.out.println("esta entre 10 e 20");

    }

    // Senha simples
    // Peca uma senha. Se for igual a "1234 OK, senao negado
     String senha = "1234";
        System.out.println("digite uma senha!");
        String tentativa = entrada.nextLine();
        if(senha.equals(tentativa)){
            System.out.println("acesso concedido");
        }
        else{
            System.out.println("acesso negado");
        }














    }

}

