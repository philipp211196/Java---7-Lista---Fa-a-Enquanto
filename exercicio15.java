package Exercicios_lista8;

import java.util.Scanner;

public class exercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe suas horas de voo ");
        double manutencao = 0, horas = 0;
        String contador;
        do {
            manutencao = sc.nextDouble();
            horas = manutencao + horas;
            if (horas <20){
            System.out.printf( "Seu tempo de voo dentro dos parametros. %.2f%n",horas);}
        } while (horas < 20);
        System.out.printf("Tempo de voo, fora dos parametros, retorne a base para manutenção %.2f%n hr/s",horas);
        sc.close();
    }}

