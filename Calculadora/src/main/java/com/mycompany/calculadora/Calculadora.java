/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculadora;

/**
 *
 * @author adria
 */import java.util.Scanner;
public class Calculadora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("digite o seu peso: KG");
        float peso =scanner.nextFloat();
        System.out.print("Digite a altura: MT");
        float altura = scanner.nextFloat();
        float imc = peso/Math.nextDown(altura/2);
        
        System.out.print("seu peso e KG:" +peso);
        System.out.print("sua altura e MT:" +altura);
        System.out.print("seu IMC e" +imc);
        scanner.close();
    }
}
