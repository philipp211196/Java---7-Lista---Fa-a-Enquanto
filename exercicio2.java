package Exercicios_lista8;

import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a pressão para adicionar a caldeira (em PSI) faremos a conversão para bar.");
        System.out.println("1 BAR equivale a 14,5 PSI.");
        double bar, psi;
        String v;
        do {psi=sc.nextDouble();
            bar= psi*0.069;
            System.out.printf("Adicionado: %.2f%n BAR de pressão.",bar);
            v = (bar>20)?"Valor muito elevado":(bar<10)?"Valor abaixo do ideal.":" ";
            System.out.println(v);
        }while (bar<10 | bar>20);
        System.out.println("Valor de pressão ideal.");
        sc.close();
    }
}
