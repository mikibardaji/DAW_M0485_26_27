/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objectes;

import java.util.Random;

/**
 *
 * @author mabardaji
 */
public class Jugador {
    private String nom;
    private int potenciaMinima;
    private Direccio sentit;
    
    //Es pot crear (només nom, amb una potència mínima inicial per exemple de 10, i direcció esquerra) 
    public Jugador(String nom)
    {
        this.nom = nom;
        this.potenciaMinima = 10;
        this.sentit = Direccio.ESQUERRA;
    }
    //complet passant-li tots els parametres.

    public Jugador(String nom, int potenciaMinima, Direccio sentit) {
        this.nom = nom;
        this.potenciaMinima = potenciaMinima;
        this.sentit = sentit;
    }

    public String getNom() {
        return nom;
    }

    public int getPotenciaMinima() {
        return potenciaMinima;
    }

    public Direccio getSentit() {
        return sentit;
    }
 
    public void setSentit(String dir)
    {
        this.sentit = Direccio.valueOf(dir);
    }
    /*
    Té un mètode per entrenar (sense paràmetres) 
    que sempre augmenta la seva potència mínima en 10 punts, 
    sense poder superar mai el topall de 80. 
    */
    public void entrenar()
    {
        this.potenciaMinima += 10;
        if (this.potenciaMinima> 80)
        {
            this.potenciaMinima = 80;
        }
    }
    
    //També té un mètode per xutar, que retorna una 
    //força aleat?ria entre el seu mínim actual i 100.
    public int xutar()
    {
        Random rd = new Random();
        int forza = rd.nextInt(potenciaMinima, 101);
        return forza;
    }

}   
    
