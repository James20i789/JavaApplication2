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
public class examen04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int nota;
        System.out.println("Ingrese una nota del 0 a 100");
        nota = sc.nextInt();
        if (nota>=90 && nota <=100) {
            System.out.println("Calificaion:A");
        }
        else if(nota>=80) {
            System.out.println("Calificacion:B");
        }
            else if(nota>=70){
                System.out.println("Calificaion:C");
        }
            else if(nota>=60){
                System.out.println("Calificacion:D");
            }
            else if(nota>= 0){
                System.out.println("Calificacion:F");  
            }
            else {
                System.out.println("Numero invalido");
            }
    }
    
    
}
