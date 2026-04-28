package Exercicios_lista8;

import java.util.Scanner;

public class exercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Há 100 unidades de matéria-prima,quantas gostaria de usar?");
        int total=100,a;
        do {a=sc.nextInt();
            if (a>100|a<0){
                System.out.println("Numero invalido");
                System.out.println("Favor digitar novamente.");
            }
            if (a<100&a>0){
                total=total-a;
                System.out.println("Unidades de matéria-prima restantes: "+total);
            }
        }while (total>10);
        System.out.println("Unidades totais menores ou igual a 10, finalizando...");
        sc.close();
    }
}