/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Objectes;

/**
 *
 * @author mabardaji
 */
public class Punto {
   private int x;
   private int y;

    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        //validació abans de canviar
        this.x = x;
        //validacio posterior deixara de ser void per retornar algo per saber si ha anat bé.
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
   
    public void imprime() 
    {
        System.out.println("(" + this.getX() + "," + this.getY() + ")");
    }
    
    public void setXY(int x, int y)
    {
        this.x = x;
        this.y = y;
    }
    
    public void desplaza(int dx, int dy)
    {
        this.x += dx;
        this.y += dy;
    }
    
    public double distancia(Punto p)
    {
        int disX = this.getX() - p.getX();
        int disY = this.getY() - p.getY();
        disX = disX * disX;
        disY = disY * disY;
        double suma = disX + disY;
        double distancia = Math.sqrt(suma);
        return distancia;
    }
   
   
}
