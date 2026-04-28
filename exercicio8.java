package Exercicios_lista8;

import java.util.Scanner;

public class exercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite (0) se estiver tudo bem ou (1) somente em casos de EMERGENCIA.");
        int a;
        String b;
        do {a=sc.nextInt();
            b = (a==0)?"Operação normal":(a==1)?"ESTADO DE EMERGENCIA, reiniciando sistemas...":"Numero invalido.";
            System.out.println(b);
        }while (a==0 | a!=1);
        sc.close();
    }
}
