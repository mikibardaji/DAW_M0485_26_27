/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pedrapapertisoramodular;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author mabardaji
 */
public class PedraPaperTisoraModular {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int contadorUsuario=0, contMaquina=0;
        int elecUsuario, elecMaquina, quienGana;
        
        do{
            elecUsuario = eleccionUsuario();
            elecMaquina = eleccionMaquina();

            imprimirEleccion(elecUsuario, true);
            imprimirEleccion(elecMaquina, false);

            quienGana = guanyador(elecUsuario, elecMaquina);
            //5,6,7
            if (quienGana==6)
            {
                System.out.println("Empate");
            }
            else if (quienGana ==5)
            {
                System.out.println("Gana el jugador");
                contadorUsuario = actualizarContador(contadorUsuario);
            }
            else if (quienGana==7)    
            {
                System.out.println("Has perdido el juego");
                contMaquina = actualizarContador(contMaquina);
            }

            mostrarMarcador(contadorUsuario, contMaquina);
            
        }while (seguirJugando(contadorUsuario, contMaquina));
         
        if (contadorUsuario >=3)
        {
            System.out.println("FELICIDADES!!!!");
        }
        else
        {
            System.out.println("LOOOOOOSEEEERR!!!");
        }
        //System.out.println("El ganador es " + quienGana);
        //System.out.println("eleccion Maquina " + eleccionMaquina());
        //System.out.println("actualizador contador 0 " + actualizarContador(0));
        //mostrarMarcador(5, 7);
        //System.out.println("Ganador (1,1)" + guanyador(1, 0));
        //imprimirEleccion(2, false);
    }
    
    public static boolean seguirJugando(int contJugador, int contMaquina)
    {
        boolean seguir=true;
        if (contJugador>=3 || contMaquina >=3)
        {
            seguir = false;
        }
//        else
//        {
//            seguir = true;
//        }
        return seguir;
    }
    
    public static void imprimirEleccion(int valorEscogido, boolean esJugador)
    {
        String quien;
        final int PIEDRA = 0;
        final int PAPEL = 1;
        final int TIJERA = 2;
        quien = esJugador ? "El jugador ha escogido " : "La maquina ha escogido ";
        /*if (esJugador==true)
        {
        quien = "El jugador ";
        }
        else
        {
        quien = "La maquina ";
        }*/
        switch (valorEscogido) {
            case PIEDRA:
                //quien = quien + " PIEDRA";
                System.out.println(quien + " Piedra");
                break;
            case PAPEL:
                System.out.println(quien + " Papel");
                break;
        //System.out.println(quien);
            case TIJERA:
                System.out.println(quien + " Tijera");
                break;
            default:
                break;
        }
    }
    
    public static int guanyador(int jugadaUsuario, int jugadaMaquina)
    { /*1 ganador jugador , 2 maquina y 0 empate)*/
        int resultado;
        final int PIEDRA = 0;
        final int PAPEL = 1;
        final int TIJERA = 2;
        if (jugadaUsuario==PAPEL && jugadaMaquina==PIEDRA)
        {
            resultado = 5;
        }
        else if (jugadaUsuario==TIJERA && jugadaMaquina==PAPEL)
        {
            resultado = 5;
        }
        else if (jugadaUsuario==PIEDRA && jugadaMaquina==TIJERA)
        {
            resultado = 5;
        }
        else if (jugadaUsuario == jugadaMaquina)
        {
            resultado = 6; //empate
        }
        else
        {
            resultado = 7; //maquina
        }
        return resultado;
            
    }
    public static int eleccionUsuario()
    {
        Scanner sc = new Scanner(System.in);
        int num;
        do
        {
            System.out.print("Elige Piedra(0), Papel(1) o Tijera(2): ");
            num = sc.nextInt();
            if (num<0 || num>2)
            {
                System.out.println("Numero no valido -> " + num);
            }
        }while(num<0 || num>2);
        return  num;
    }
    
    public static int eleccionMaquina()
    {
        Random rd = new Random();
        int numMaquina = rd.nextInt(0, 3);
        return numMaquina;
    }

    public static int actualizarContador(int contador)
    {
        contador++;
        return contador;
    }
    
    public static void mostrarMarcador(int puntosUsuario, int puntosMaquina)
    {
        System.out.println("*** MARCADOR ACTUAL ***");
        System.out.println("*   Usuario: " + puntosUsuario + "        *");
        System.out.println("*   Maquina: " + puntosMaquina + "        *");
        System.out.println("***********************");
    }
            
}

