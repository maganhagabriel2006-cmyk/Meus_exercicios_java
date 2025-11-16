/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.entradadedados;

/**
 *
 * @author adria
 */import java.util.Scanner;
public class EntradadeDados {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite seu nome");
        String nome = entrada.nextLine();
        System.out.println("digite sua idade:");
        int idade = entrada.nextInt();
        
        System.out.println("seu nome e:" + nome);
        System.out.println("sua idade" +idade+"anos");
    }
}
