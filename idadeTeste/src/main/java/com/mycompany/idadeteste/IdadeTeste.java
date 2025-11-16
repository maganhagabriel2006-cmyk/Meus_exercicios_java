/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.idadeteste;

/**
 *
 * @author Gabriel Maganha
 */import java.util.Scanner;
public class IdadeTeste {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite sua idade");
          int idade = scanner.nextInt();
        
          if(idade <= 12){
              System.out.println("voce e criança");
          }else if(idade <=17){
              System.out.println("voce e adolescente");
          }else if(idade <=59){
              System.out.println("voce e adulto");
          }else{
              System.out.println("voce e idoso");
          }
          scanner.close();
      
    }
}
