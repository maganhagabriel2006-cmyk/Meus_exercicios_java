/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.soma;

/**
 *
 * @author adria
 */import java.util.Scanner;
public class Soma {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n1,n2,n3, soma;
        System.out.println("digite o primeiro numero");
        n1 = scanner.nextInt();
        System.out.println("digite o segundo numero:");
        n2 = scanner.nextInt();
        System.out.println("digite o terceiro numero:");
        n3 = scanner.nextInt();
        soma = n1 + n2 + n3;
        System.out.println("a oma dos numero e:" +soma);
    }
}
