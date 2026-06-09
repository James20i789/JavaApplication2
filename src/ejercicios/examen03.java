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
public class examen03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int numero; 
        System.out.println("Ingrese numero del 1 al 7");
        numero = sc.nextInt();
        switch (numero){
            case 1 :
                System.out.println("El dia es lunes");
                break;
            case 2:
                System.out.println("El dia es martes");
                    break;
                    case 3 :
                System.out.println("El dia es miercoles");
                break;
                case 4 :
                System.out.println("El dia es jueves");
                break;
                case 5 :
                System.out.println("El dia es viernes");
                break;
                case 6 :
                System.out.println("El dia es sabado");
                break;
                case 7 :
                System.out.println("El dia es domingo");
                break;
                default:
                System.out.println("El numero es invalido");
                
            }
               
        }
    }
    

