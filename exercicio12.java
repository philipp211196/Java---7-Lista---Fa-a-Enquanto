package Exercicios_lista8;

import java.util.Scanner;

public class exercicio12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("A peça produzida está em um bom estado?");
        System.out.println("Se sim digite (OK) se não digite (DEFEITO).");
        String a;
        int b=0;
        do {a = sc.nextLine();
            while (!a.equals("OK")&!a.equals("ok") &!a.equals("DEFEITO")&!a.equals("defeito")){
                System.out.println("Texto invalido.");
                a = sc.nextLine();
            }
        b = (a.equals("OK")|a.equals("ok"))?b:(a.equals("DEFEITO")|a.equals("defeito"))?b+1:0;
            System.out.println("Quantidade de defeitos atual: "+b+" (maximo de 5)");
        }while (b<5);
        System.out.println("Quantidade maxima de defeitos atingidos, interrompendo produção...");
        sc.close();
    }
}
