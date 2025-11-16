/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.diadasemana;

/**
 *
 * @author adria
 */import java.util.Scanner;
public class DiadaSemana {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        switch ("dia"){
            case "sab":
                System.out.print("sabado");
                break;
            case "dom":
                System.out.print("domingo");
                break;
            default:
                System.out.print("dia da semana");
        }
    }
}
