package Exercicios_lista8;

import java.util.Scanner;

public class exercicio11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double b = 0, consumo;
        String energia;
        System.out.println("Digite o consumo de energia atual ");
        do {
            consumo = sc.nextDouble();
            b = b + consumo;
            energia = (b <= 500) ? "Consumo abaixo do ideal " + b + " KW/H" : "Consumo dentro dos parametros " + b + " KW/H";
            System.out.println(energia);
        } while (b < 500);
        sc.close();
    }


}