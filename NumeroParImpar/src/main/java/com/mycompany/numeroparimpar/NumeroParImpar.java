/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.numeroparimpar;

/**
 *
 * @author adria
 */import java.util.Scanner;
public class NumeroParImpar {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero inteiro");
        double num = scanner.nextDouble();
        
        if(num %2==0){
            System.out.print("o numero e par");
        }else{
            System.out.print("o numero e impar");
        }
        scanner.close();
    }
}
