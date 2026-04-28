package Exercicios_lista8;

import java.util.Scanner;

public class exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe a umidade relativa do ar .");
        double temperatura;
        String B;
        do {
            temperatura = sc.nextDouble();
                B = (temperatura >= 40 & temperatura <= 60) ? "Umidade relativa ideal atingida ." : "Umidade fora dos parametros suportados.";
            System.out.println(B);
        } while (temperatura < 40 | temperatura > 60);
        sc.close();
    }
}
