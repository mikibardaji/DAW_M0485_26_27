/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jocpreguntes;

/**
 *
 * @author mabardaji
 */
public class JocPreguntes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int puntosGanados=0, punto;
        String respuesta;
        
        respuesta = PreguntasCastano.PrimeraPregunta();
        punto = PreguntasCastano.respostaPrimera(respuesta);
        puntosGanados += punto;
        
        respuesta = PreguntasAdam.preguntaPrimera();
        punto = PreguntasAdam.respostaPrimera(respuesta);
        puntosGanados += punto;
        
        respuesta = PreguntasCesc.preguntaPrimera();
        punto = PreguntasCesc.respostaPrimera(respuesta);
        puntosGanados += punto;

        respuesta = PreguntesDaniel.PrimeraPregunta();
        punto = PreguntesDaniel.respostaPrimera(respuesta);
        puntosGanados += punto;

        respuesta = GurleenLibreria.preguntaPrimera();
        punto = GurleenLibreria.respuestaPrimera(respuesta);
        puntosGanados += punto;        

        PreguntasBarea.preguntaPrimero();
        punto = PreguntasBarea.respostaPrimero();
        puntosGanados += punto;   

        respuesta = preguntasudip.preguntaPrimera();
        preguntasudip.respostaPrimera(respuesta);
        puntosGanados += punto;   
        
        respuesta = preguntapremerashafaq.preguntaPrimera();
        punto = preguntapremerashafaq.respostaPrimera(respuesta);
        puntosGanados += punto;   
        
        
        System.out.println("Total de puntos " + puntosGanados);
        
        
        
        
    }
    
}
