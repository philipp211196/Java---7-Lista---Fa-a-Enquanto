package Exercicios_lista8;

import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int senha;
        String nome, entrada;
        System.out.println("Seja bem vindo, por favor digite seu nome");
        nome = sc.nextLine();
        System.out.println(nome + " Digite sua senha de 4 digitos. ");
        do {
            senha = sc.nextInt();
            entrada = (senha == 1234) ? "Seja bem vindo " + nome : "Senha incorreta, digite novamente " + nome;
            System.out.println(entrada);
        } while (senha != 1234);
        sc.close();
    }
}
