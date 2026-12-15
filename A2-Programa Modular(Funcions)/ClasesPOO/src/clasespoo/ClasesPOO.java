/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clasespoo;

import Objectes.Punto;
import Objectes.Rectangulo;

/**
 *
 * @author mabardaji
 */
public class ClasesPOO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //pruebasPunto();
        System.out.println("Creo rectangulos");
        Rectangulo r1 = new Rectangulo(0, 0, 5, 5);
        Rectangulo r2 = new Rectangulo(7, 9, 12, 13); // Erróneo -> Mostrará error
        
        
        System.out.println("\n=== 2. ESTADO INICIAL ===");
        r1.imprimir();
        r2.imprimir();
       
        // 2. Uso de getters individuales
        System.out.println("\n=== 3. USO DE GETTERS EN R1 ===");
        System.out.println("x1 = " + r1.getX1() + ", y1 = " + r1.getY1());
        System.out.println("x2 = " + r1.getX2() + ", y2 = " + r1.getY2());
         System.exit(0); //parar el programa
        System.out.println("Área de r1: " + r1.getArea() + " | Perímetro de r1: " + r1.getPerimetro());

        // 3. Modificaciones válidas con setters
        System.out.println("\n=== 4. MODIFICACIONES VÁLIDAS EN R1 ===");
        r1.setX1(1);
        r1.setY1(2);
        r1.setX2(8);
        r1.setY2(10);
        r1.imprimir();

        // 4. Pruebas con valores erróneos en los setters (no deben guardarse)
        System.out.println("\n=== 5. PRUEBAS CON VALORES ERRÓNEOS EN SETTERS (R1) ===");
        r1.setX1(12); // Error: 12 no es menor que x2 (8)
        r1.setY1(10); // Error: 10 no es menor que y2 (10)
        r1.setX2(0);  // Error: 0 no es mayor que x1 (1)
        r1.setY2(1);  // Error: 1 no es mayor que y1 (2)

        System.out.println("\nEstado de r1 tras intentos erróneos (debe seguir en (1,2)(8,10)):");
        r1.imprimir();

        // 5. Arreglamos r2 usando setters (primero x2 e y2 para que sean > 0)
        System.out.println("\n=== 6. CONFIGURACIÓN VÁLIDA DE R2 ===");
        r2.setX2(6);
        r2.setY2(8);
        r2.setX1(2);
        r2.setY1(3);
        r2.imprimir();
        
    }
    
    public static void pruebasPunto()
    {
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
