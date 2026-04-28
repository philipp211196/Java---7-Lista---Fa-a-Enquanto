package Exercicios_lista8;

import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe seu nome de usuario.");
        String nome,a;
        do {nome = sc.nextLine();
            a= (nome.equals("ADMIN")|nome.equals("admin"))?"Usuario aceito, bem vindo ADMIN.":"Usuario incorreto, porfavor digite novamente.";
            System.out.println(a);
        }while(!nome.equals("ADMIN")|nome.equals("admin"));
        sc.close();
    }
}
