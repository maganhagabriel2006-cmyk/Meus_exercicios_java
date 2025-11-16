/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.somanumerosintervalo;

/**
 *
 * @author adria
 */import java.util.Scanner;
public class SomaNumerosIntervalo {

    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.print("digite o limite");
        double limite =scanner.nextDouble();
        double somaTotal = 0 ;
        for(int i=1; i<=limite; i++){
            somaTotal = somaTotal + i;
            i=i+i;
        }
       System.out.print("a soma total e " + somaTotal);
       scanner.close();
    }
}
