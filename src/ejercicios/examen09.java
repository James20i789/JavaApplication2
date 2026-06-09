/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicios;

import java.util.Scanner;

/**
 *
 * @author REDES-PC3
 */
public class examen09 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int numero;
        System.out.println("Ingrese numero");
        numero = sc.nextInt();
        if(numero % 5 ==0 && numero% 11==0){
            System.out.println("el numero es divisible entre 5 y 11 al mismo tiempo");
        }
        else{
            System.out.println("el numero no es divisible por 5 y por 11 al mismo tiempo");
        }
    }
    
}
