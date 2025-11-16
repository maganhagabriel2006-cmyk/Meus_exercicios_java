/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.perimetrotriangulo;

/**
 *
 * @author GabrielMaganha
 */import java.util.Scanner;//esse aqui importa o java sem ele o programa nao funciona
public class PerimetroTriangulo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);//esse codigo chama o java
        System.out.println("Digite o lado a do triangulo");
        double a = scanner.nextDouble();
        System.out.print("Digite o lado b do triangulo");
        double b = scanner.nextDouble();
        double c = Math.sqrt(a *a+b*b);
        
        double perimetro = a+b*b;
        System.out.print("o perimetro e" + perimetro);
        scanner.close();
    }
    
}
