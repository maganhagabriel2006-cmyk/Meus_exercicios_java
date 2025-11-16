/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.parimpar;

/**
 *
 * @author adria
 */import java.util.Scanner;
public class ParImpar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero ");
        int numero =scanner.nextInt();
        
        if(numero %2==0){
            System.out.println("numero par");
        }else if(numero %1==0){
            System.out.println("impar");
        }
        scanner.close();
        
    }
}
