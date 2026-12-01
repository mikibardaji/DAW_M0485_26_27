/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examena2;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author mabardaji
 */
public class ExamenA2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        double puntsJugador = 0, puntsBanca = 0;
        double puntsCarta;
        boolean jugadorPlantat = false;
        int numCarta, palCarta;
        Scanner sc = new Scanner(System.in);
        do{
            if(jugadorVolCarta(puntsJugador))
            {
                numCarta = NumeroCartaAleatori();
                palCarta = palCartaAleatori();
                System.out.println("Carta Jugador");
                imprimirCarta(numCarta, palCarta);
                sc.nextLine();
                puntsCarta = puntsCarta(numCarta);
                puntsJugador = acumularPuntsCarta(puntsJugador, puntsCarta);
            }
            else
            {
                jugadorPlantat = true;
            }
            
            if (puntsJugador<= 7.5 && bancaDemanaCarta(puntsJugador, puntsBanca))
            {
                numCarta = NumeroCartaAleatori();
                palCarta = palCartaAleatori();
                System.out.println("Carta banca");
                imprimirCarta(numCarta, palCarta);
                sc.nextLine();
                puntsCarta = puntsCarta(numCarta);
                puntsBanca = acumularPuntsCarta(puntsBanca, puntsCarta);
            }
            
            mostrarMarcador(puntsJugador, puntsBanca);
            sc.nextLine();
        }while(puntsJugador<= 7.5 && puntsBanca <= 7.5 && !jugadorPlantat);
        
        
        while (puntsJugador<=7.5 && bancaDemanaCarta(puntsJugador, puntsBanca))
        {
            numCarta = NumeroCartaAleatori();
            palCarta = palCartaAleatori();
            System.out.println("Carta banca");
            imprimirCarta(numCarta, palCarta);
            puntsCarta = puntsCarta(numCarta);
            puntsBanca = acumularPuntsCarta(puntsBanca, puntsCarta);
            mostrarMarcador(puntsJugador, puntsBanca);
            sc.nextLine();//pausa
        }
        
        if (GuanyaJugador(puntsJugador, puntsBanca))
        {
            System.out.println("Has guanyat");
        }
        else
        {
            System.out.println("Has perdut... ");
        }
        
    }
    
    
     public static int NumeroCartaAleatori() {
        Random rand = new Random();
        int numero = rand.nextInt(1,11); // Genera un número entre 1 i 10
        switch (numero) {
            case 8:
                numero = 10;
                break;
            case 9:
                numero = 11;
                break;
            case 10:
                numero = 12;
                break;
            default:
                break;
        }
        return numero;
    }

    public static int palCartaAleatori() {
        Random rand = new Random();
        return rand.nextInt(1,4); // Genera un número entre 1 i 4
    }
 
    public static void imprimirCarta(int numeroCarta, int numeroPal) {
        String nomCarta;
        switch (numeroCarta) {
            case 10:
                nomCarta = "Sota";
                break;
            case 11:
                nomCarta = "Cavall";
                break;
            case 12:
                nomCarta = "Rei";
                break;
            default:
                nomCarta = String.valueOf(numeroCarta);
                break;
        }

        String nomPal = "";
        switch (numeroPal) {
            case 1:
                nomPal = "OROS";
                break;
            case 2:
                nomPal = "BASTOS";
                break;
            case 3:
                nomPal = "ESPASES";
                break;
            case 4:
                nomPal = "COPAS";
                break;
        }

        System.out.println("Carta: " + nomCarta + " de " + nomPal);
    }

    public static double puntsCarta(int numeroCarta) {
        if (numeroCarta >= 10 && numeroCarta <= 12) {
            return 0.5;
        }
        return numeroCarta;
    }

    public static boolean bancaDemanaCarta(double puntsJugador, double puntsBanca) {
        if ((puntsJugador <= 7.5 && puntsBanca < puntsJugador) || puntsBanca < 5) {
            return true;
        }
        return false;
    }

    public static boolean jugadorVolCarta(double puntsAcumulats) {
        if (puntsAcumulats > 7.5) {
            return false;
        }

        Scanner sc = new Scanner(System.in);
        System.out.print("Vols una carta més? (SI/NO): ");
        String resposta = sc.nextLine().trim();

        if (resposta.equalsIgnoreCase("SI")) {
            return true;
        }
        return false;
    }    
    
    public static boolean GuanyaJugador(double puntsJugador, double puntsBanca) {
        if ((puntsJugador <= 7.5 && puntsJugador > puntsBanca) || puntsBanca > 7.5) {
            return true;
        }
        return false;
    }
    
    public static void mostrarMarcador(double puntsJugador, double puntsBanca) {
        System.out.println("************");
        System.out.println("Jugador: " + puntsJugador);
        System.out.println("Banca: " + puntsBanca);
        System.out.println("************");
    }
        
    public static double acumularPuntsCarta(double puntsAcumulats, double puntsNovaCarta) {
        return puntsAcumulats + puntsNovaCarta;
    }
}
