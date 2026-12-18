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
public class Moneda {
    private int valor;
    private boolean powerUp;
    
    public Moneda()
    {
        Random rd = new Random();
        valor = rd.nextInt(1, 101);
        if (valor%3==0)
        {
            powerUp = true;
        }
        else
        {
            powerUp = false;
        } 
    }
    
    public boolean hasPowerUp()
    {
        return powerUp;
    }

    public int getValor() {
        return valor;
    }
    
    
}
