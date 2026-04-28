package Exercicios_lista8;

import java.util.Scanner;

public class exercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nome, cracha;
        System.out.println(" Digite o seu nome com a inicial do sistema S 'Exemplo SENAI'.");
        nome = sc.nextLine();
        cracha = nome.split(" ")[0];
        do {
            if (!cracha.equals("SENAI")){
                System.out.println("Acesso negado, digite novamente.");
                nome = sc.nextLine();
                cracha = nome.split(" ")[0];

            }

        } while (!cracha.equals("SENAI"));
        System.out.println("Acesso autorizado bem vindo " + nome);
        sc.close();
    }
}
