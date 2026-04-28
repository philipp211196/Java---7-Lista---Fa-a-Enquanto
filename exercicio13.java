package Exercicios_lista8;

import java.util.Scanner;

public class exercicio13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Forneça o tempo total de maquina ligada e o seu tempo produzindo.");
        System.out.println("Forneça para 3 maquinas.");
        double p,t,cont=0,a;
        do {cont++;
            System.out.println("Maquina: "+cont);
            p=sc.nextInt();
            t=sc.nextInt();
            a=p/t;
            System.out.printf("Tempo disponivel: %.2f%n",a);

        }while(cont<3);
        sc.close();
    }
}
