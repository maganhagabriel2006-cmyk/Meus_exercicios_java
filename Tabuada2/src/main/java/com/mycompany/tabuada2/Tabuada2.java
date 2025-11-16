/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tabuada2;

/**
 *
 * @author adria
 */import java.util.Scanner;
public class Tabuada2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int i = 0, tabuada =0, resultado = 0;
        System.out.println("Digite a tabuda desejada:");
        tabuada = scanner.nextInt();
        System.out.println("tabuada do" +tabuada+":");
        
        for( i=1; i<=10;i=i+1){
            resultado = i*tabuada;
            System.out.println(tabuada +"x" +i+"=" +resultado);
        }
        scanner.close();
    }
}
