package Exercicios_lista8;

import java.util.Scanner;

public class exercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("O tanque de óleo esta vazio, digite o valor para enche-lo.");
        int a,b=0;
        String c;
        do {a = sc.nextInt();
            b=b+a;
            c=(b<80)?"Enchendo, adicione mais óleo.":"Capacidade ideal atingida.";
            System.out.println(c+" Capacidade atual em: "+b+"%");
        }while(b<80);

        sc.close();
    }
}
