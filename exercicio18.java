package Exercicios_lista8;

import java.util.Scanner;

public class exercicio18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double lance, valores = 0;
        System.out.println("Seja bem-vindo ao nosso leilão do Tigrão, de um Iphone 37 ProMaxx, o ultimo feito pelo mestre Jobs. ");
        System.out.println("Para sair do leilão do Tigrão digite 0 ");
        System.out.println("Para continuar digite seu nome.");
        String nome, resultado;
        nome = sc.nextLine();
        System.out.println(nome + " insira o seu lance, valor do item 50000");
        do {
            lance = sc.nextDouble();
            valores = lance + valores;
            resultado = (valores >= 50000 & valores!=0) ? "Parabens " + nome + " Seu lance superou todos os outros, você ganhou o Iphone 37 ProMaxx, R$:" + valores :
                    "Bom lance, mas você consegue melhorar, vamos lá " + nome + " R$:" + valores;
            System.out.println(resultado);


        } while (lance !=0);
        System.out.println("Obrigado pela sua presença. O leilão do tigrão encerra aqui.");

        sc.close();


    }
}

