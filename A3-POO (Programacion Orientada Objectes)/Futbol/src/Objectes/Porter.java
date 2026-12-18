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
public class Porter {
    private String nom;
    private int reflexos;
    private Direccio sentit;

    public Porter(String nom) {
        this.nom = nom;
        this.reflexos = 50;
        //sentit val null
    }

    public Porter(String nom, int reflexos, Direccio sentit) {
        this.nom = nom;
        this.reflexos = reflexos;
        this.sentit = sentit;
    }

    public String getNom() {
        return nom;
    }

    public int getReflexos() {
        return reflexos;
    }

    public Direccio getSentit() {
        return sentit;
    }

    public void asignarSentit() {
        Random rd = new Random();
        int dire = rd.nextInt(0, 3);
             if (dire == 0)
             {
                 this.sentit = Direccio.CENTRE;
             }
             else if (dire == 1)
             {
                 this.sentit = Direccio.DRETA;
             }
             else
             {
                 this.sentit = Direccio.ESQUERRA;
             }

    }
    
    //é un mètode per entrenar (sense paràmetres) que augmenta els seus reflexos mínims de 3 en 3, 
    //sense superar mai el topall de 75.
    public void entrenar()
    {
      this.reflexos = this.reflexos + 3;
      if (this.reflexos>75)
      {
          this.reflexos = 75;
      }
        System.out.println("Ahora sus reflejos son " + this.reflexos);
    }
    
    //i un mètode per aturar, que retorna la força de la parada (un valor aleatori entre els seus reflexos mínims i 100).
    public int aturada()
    {
        Random rd = new Random();
        int forza = rd.nextInt(reflexos, 101);
        return forza;
    }
    
}
