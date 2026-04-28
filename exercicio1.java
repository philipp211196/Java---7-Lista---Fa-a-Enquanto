package Exercicios_lista8;

import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe a temperatura da extrusora.");
        double temperatura;
        String B;
        do { temperatura= sc.nextDouble();
            B = (temperatura>=180)? "Temperatura limite atingida.":"";

        }while (temperatura<181);
        System.out.println(B);
        sc.close();
    }
}
