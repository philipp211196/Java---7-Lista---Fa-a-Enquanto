package Exercicios_lista8;

import java.util.Scanner;

public class exercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a data da manutenção preventiva.");
        int a;
        String b;
        do {
            a=sc.nextInt();
            b = (a<1 | a>31)?"Data invalida, digite novamente.":"Data valida.";
            System.out.println(b);
        }while(a<1 | a>31);
        System.out.println("Manutenção agendada para dia "+a);
        sc.close();
    }
}
