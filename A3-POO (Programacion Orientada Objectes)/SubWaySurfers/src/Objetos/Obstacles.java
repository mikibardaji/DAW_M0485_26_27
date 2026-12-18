/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objetos;

import java.util.Random;

/**
 *
 * @author mabardaji
 */
public class Obstacles {
    private TipusObstacle tipus;
    private int dificultat;
    
    public Obstacles()
    {
        Random rd = new Random();
        int ale = rd.nextInt(1, 3);
        if (ale == 1)
        {
            this.tipus = TipusObstacle.TREN;
            this.dificultat = rd.nextInt(6, 11);
        }
        else
        {
            this.tipus = TipusObstacle.BARRERA;
            this.dificultat = rd.nextInt(1, 6);
        }
        
    }

//    public TipusObstacle getTipus() {
//        return tipus;
//    }

    public String getTipus() {
        return tipus.name();
    }
    public int getDificultat() {
        return dificultat;
    }
    
    
}
