package Exercicios_lista8;

import java.util.Scanner;

public class exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o peso da caixa ");
        double peso = 0, caixa = 0;
        String contador;
        do {
            peso = sc.nextDouble();
            caixa = peso + caixa;
            contador = (caixa <= 1000) ? "Peso dentro do permitido, Boa viagem. " + caixa+ "kg" : "Peso fora dos parametros, retorne a base. " + caixa+ "kg";
            System.out.println(contador);
        } while (caixa < 1000);
        sc.close();
    }
}
