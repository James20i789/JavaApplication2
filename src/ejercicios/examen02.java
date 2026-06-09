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
public class examen02 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int num1 , num2 , num3;
        System.out.println("Ingrese el primer numero");
        num1 = sc.nextInt();
        System.out.println("Ingrese el segundo numero");
        num2 = sc.nextInt();
        System.out.println("Ingrese el tercer numero");
        num3 = sc.nextInt();
        if (num1 >= num2 && num1 >= num3) {
            System.out.println("El primer numero es mayor");
        }
        else if(num2 >= num1 && num2 >= num3) {
            System.out.println("El segundo numero es mayor");
        }
        else {
            System.out.println("El numero mayor es el tercer numero");
        
    }
        
        
        
    }
    
}
