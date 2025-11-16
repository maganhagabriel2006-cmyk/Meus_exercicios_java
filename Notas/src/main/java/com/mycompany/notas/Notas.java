/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.notas;

/**
 *
 * @author Gabriel Maganha
 */import java.util.Scanner;
public class Notas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double somaNotas = 0.0;
        double maiorNota = 0.0;
        
        int contador =1;
        System.out.println("---leitura de 10 notas---");
        
        while(contador <=10){
            System.out.print("Digite a nota do aluno"+contador+":");
            double nota = scanner.nextDouble();
            
            somaNotas += nota;
            break;
        }
        double nota=0.0;
        if( nota >= maiorNota){
            maiorNota = nota;
        }
    }
}
