/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gastorestaurante;

/**
 *
 * @author GabrielMaganha
 */import java.util.Scanner;//esse aqui importa o java sem ele o programa nao funciona
public class GastoRestaurante {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);//esse codigo chama o java
        System.out.println("digite o seu gasto");
        double gasto =scanner.nextDouble();
        double totalApagar =gasto +(gasto * 0.10);
        System.out.print("o valor a ser pago e " + totalApagar);
        scanner.close();
    }
}
