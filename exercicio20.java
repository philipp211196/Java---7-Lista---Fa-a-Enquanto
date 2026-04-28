package Exercicios_lista8;

import java.util.Scanner;

public class exercicio20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("A peça produzida está em um bom estado?");
        System.out.println("Se sim digite (OK) se não digite (DEFEITO).");
        String a;
        double b = 0,c=0,cont=0;
        do {
            a = sc.nextLine();
            while (!a.equals("OK") & !a.equals("ok") & !a.equals("DEFEITO") & !a.equals("defeito")) {
                System.out.println("Texto invalido.");
                a = sc.nextLine();
            }
            cont++;
            c = (a.equals("OK") | a.equals("ok")) ? c+1:c;
            b = (a.equals("DEFEITO") | a.equals("defeito")) ? b + 1 : b;
            System.out.println("Quantidade de defeitos atual: " + b);
            System.out.println("Quantidade de peças em bom estado: "+c);
        } while (cont < 10);
        b=(b/cont)*100;
        c=(c/cont)*100;
        System.out.println("Porcentagem de defeitos: "+b+"% ,Quantidade de peças em bom estado: "+c+ "%");

        sc.close();
    }
}

