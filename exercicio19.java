package Exercicios_lista8;

import java.util.Scanner;

public class exercicio19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Aumentando a rotação do motor, com limite de 3000RPM.");
        int a=0;
        do {
            a=a+500;
            System.out.println("RPM atuais: "+a);
        }while(a<3000);
        sc.close();
    }
}
