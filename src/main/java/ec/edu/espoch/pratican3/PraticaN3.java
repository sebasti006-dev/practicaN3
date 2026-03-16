/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.pratican3;

import java.util.Scanner;

/**
 *
 * @author Sebas
 */
public class PraticaN3 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] ventas = new int[7]; //declarar
        int valorTotal=0;
        int valMax=0;
        int ventaSuperProm=0;
        double promedio=0;
        System.out.println("Ingrese las ventas del dia ");
        for (int i = 0; i < ventas.length; i++) {
            ventas[i] = entrada.nextInt();
            valorTotal=valorTotal+ventas[i];
        }
        for (int i = 0; i < ventas.length; i++) {
            System.out.println("Venta " + i + ":" + ventas[i]); 
            
        }
        promedio=valorTotal/ventas.length;
        for (int i = 0; i < ventas.length; i++) {
            if(ventas[i]>valMax){
                valMax=ventas[i];    
            }
            if (ventas[i]>promedio) {
                ventaSuperProm++;
            }
        }
           
            System.out.println("Valor total es " +valorTotal);
            System.out.println("Promedio de la semana es "+promedio);
            System.out.println("El valor Maximo es "+valMax);
            System.out.println("N. dias superior al promedio es: "+ventaSuperProm);
    }
}
