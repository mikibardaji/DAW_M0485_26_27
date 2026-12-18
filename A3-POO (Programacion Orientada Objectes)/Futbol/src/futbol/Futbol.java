/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package futbol;

import Objectes.Direccio;
import Objectes.Jugador;
import Objectes.Porter;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author mabardaji
 */
public class Futbol {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Jugador j1 = new Jugador("Mbappe");
         Porter goalKeeper = new Porter("Joan García");
         System.out.println("=== COMENÇA LA TANDA DE 5 PENALS ===");
         String direccio="";
         Scanner sc = new Scanner(System.in);
         Random rd = new Random();
         int xut, parada, gols=0;
         for (int penaltis = 1; penaltis <= 5; penaltis++) {
             System.out.println("--- Penal "+ penaltis + " ---");
             j1.entrenar();
             boolean correcto = true;
             do
             {
                try
                {
                   System.out.println(j1.getNom() + " entrena y su potencia ahora es " + j1.getPotenciaMinima());
                   System.out.println("En que direccion quieres tirar: ");
                   direccio = sc.nextLine();
                   j1.setSentit(direccio);
                }
                catch(IllegalArgumentException e)
                {
                    System.out.println("La dirección que has puesto no es valida -> " + direccio);
                    correcto = false; // no surt del bucle
                }
             }while(!correcto);
             xut = j1.getPotenciaMinima();
             System.out.println(j1.getNom() + " xutacon fuerza" + xut);
             System.out.println(j1.getNom() + " amv direccio " + j1.getSentit());
             parada = goalKeeper.aturada();
             System.out.println(goalKeeper.getNom() + " para con " + parada);
             goalKeeper.asignarSentit();
             System.out.println(goalKeeper.getNom() + " se tira para  " + goalKeeper.getSentit());
             if (parada >= xut && j1.getSentit().equals(goalKeeper.getSentit()))
             { //aturada
                 System.out.println("Paradon!!!!");
             }
             else
             {
                 System.out.println("GOL!!!!!");
                 gols++;
                 goalKeeper.entrenar();
             }
             System.out.println("Gols marcats = " + gols);
             System.out.println("Apreta enter per seguent xut");
             sc.nextLine();
             
        }

        
        }
    
    
    
    
    
    private static void pruebas(Jugador j1, Porter goalKeeper) {
        System.out.println("nom " + j1.getNom());
        System.out.println("Potencia " + j1.getPotenciaMinima());
        System.out.println("Direccio " + j1.getSentit());
        j1.entrenar();
         j1.entrenar();
      
                
        System.out.println("Potencia " + j1.getPotenciaMinima());
        System.out.println("Xuto " + j1.xutar());
       
        
        System.out.println("nom " + goalKeeper.getNom());
        System.out.println("reflexos " + goalKeeper.getReflexos());
        System.out.println("Direccio " + goalKeeper.getSentit());
        goalKeeper.asignarSentit();
        System.out.println("Direccio " + goalKeeper.getSentit());
        goalKeeper.entrenar();
         System.out.println("reflexos " + goalKeeper.getReflexos());
         System.out.println("Aturada " + goalKeeper.aturada());
    }
   
    
}
