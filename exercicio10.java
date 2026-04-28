package Exercicios_lista8;

import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade de peças produzidas em cada Turno.");
        int cont = 0;
        double a, b = 0;
        do {
            cont++;
            System.out.println("Turno atual: " + cont);
            a = sc.nextDouble();
            b = b + a;
            System.out.println("Quantidade total produzida até então: " + b);
        } while (cont < 5);
        b = b / cont;
        System.out.println("Média total de peças produzidas em 5 turnos: " + b);
    }
}
