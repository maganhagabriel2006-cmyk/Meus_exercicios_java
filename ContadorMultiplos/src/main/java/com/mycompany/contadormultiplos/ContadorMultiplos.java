/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.contadormultiplos;

/**
 *
 * @author adria
 */import java.util.Scanner;
public class ContadorMultiplos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o limite maximo");
        double limiteMaximo = scanner.nextDouble();
        System.out.print("Digite um divisor");
        double divisor = scanner.nextDouble();
        double multiplosEncontrados = scanner.nextDouble();
        limiteMaximo = 20;
        divisor = 3;
        multiplosEncontrados = 0;
        
        for(int i=1; i <= limiteMaximo; i++){
            
        }if( % divisor==0){
            multiplosEncontrados++;
        }
    }
   
}

