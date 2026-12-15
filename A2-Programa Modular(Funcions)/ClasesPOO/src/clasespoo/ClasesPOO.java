/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasespoo;

import Objectes.Punto;

/**
 *
 * @author mabardaji
 */
public class ClasesPOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Punto p1, p2, p3; //apunten a null
        p1 = new Punto(2, 7);
        p2 = new Punto(4,3);
        p3 = new Punto(4,9);
        
        p1.imprime();
        p2.imprime();
        p1.setXY(5, 5);
        p1.imprime();
        p1.desplaza(1, 2);
        p1.imprime();
        System.out.println("La distancia entre p1 y p2 es " + p1.distancia(p2));
        
    }
    
}
