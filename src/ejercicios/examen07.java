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
public class examen07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int edad;
        System.out.println("Ingrese su edad");
     edad = sc.nextInt();
     if(edad >=0 && edad <=2) {
         System.out.println("Eres un bebe");
     }
         else if(edad >=3 && edad<=12){
             System.out.println("Eres un adolecente");
     }
         else if(edad >= 18 && edad<=65){
             System.out.println("Eres un adulto");
             
         }
         else if(edad >65 && edad <=120) {
             System.out.println("Eres un adulto mayor");
            
         }
         else{
             System.out.println("Numero invalido");
         }
    }
    
}
