/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objetos;

/**
 *
 * @author mabardaji
 */
public class Jugador {
    
    private final String nom;
    private int puntuacion;
    private int distanciaAcumulada;
    private int energia;
    private boolean powerUp;
    private final int INCREMENTO_POWERUP;
    
    public Jugador(String nom)
    {
        this.nom = nom;
        this.puntuacion = 0;
        this.distanciaAcumulada = 0;
        this.energia = 50;
        this.powerUp = false;
        INCREMENTO_POWERUP = 3;
    }

    public String getNom() {
        return nom;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public int getDistanciaAcumulada() {
        return distanciaAcumulada;
    }

    public int getEnergia() {
        return energia;
    }

    public boolean isPowerUp() {
        return powerUp;
    }
    
    public int correr() //candidato a ser void
    {
        int distancia=2;
        if (this.powerUp)
        {
            distanciaAcumulada += distancia * INCREMENTO_POWERUP; 
        }
        else
        {
            distanciaAcumulada += distancia; 
        }
        return distanciaAcumulada;
    }
    
    public void recollirMoneda(Moneda coin)
    {
        puntuacion += coin.getValor();
//        if (coin.hasPowerUp())
//        {
//            this.powerUp = true;
//        }
//        else
//        {
//            this.powerUp = false;
//        }
        
        this.powerUp = coin.hasPowerUp(); 
    }
    
    public void xocar(Obstacles obs)
    {
        this.energia -= obs.getDificultat();
    }
}
