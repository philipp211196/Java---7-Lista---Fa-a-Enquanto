package Exercicios_lista8;

import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contagem = 0,b = 0;
        do {
            contagem++;
            System.out.println(contagem);
        } while (contagem < 50);
        sc.close();
    }
}
