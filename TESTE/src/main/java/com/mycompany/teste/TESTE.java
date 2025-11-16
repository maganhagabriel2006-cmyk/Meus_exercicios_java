/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.teste;

/**
 *
 * @author adria
 */import java.util.Scanner;
public class TESTE {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero");
        int numero = scanner.nextInt();
        for (int i=0;i<=10;i++){
            
            System.out.println(numero +"x"+i+"="+(numero*i));
        }
    }
}
