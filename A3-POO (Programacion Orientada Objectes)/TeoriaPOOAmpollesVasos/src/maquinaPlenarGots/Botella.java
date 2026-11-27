/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package maquinaPlenarGots;

/**
 *
 * @author mabardaji
 */
public class Botella {
    //Atributs objecte
    //capacitatTotal
    private final int mlCapacitatTotal=0; //per ara sempre private que vol dir que ningu PER FORA LI POT CANVIAR EL VALOR
    //TipusLiquid
    //material
    private String material; //para la maquina de servir no es importante, pero para el objeto botella SI
    //liquidActual
    private int liquidActual;
    //tapon
    public boolean tapon;
    //marca
    
    //metodes que son funcions/metodes que faran canviar el nostre objecte
    //o que mostraran coses del nostre objecte.
    
    
    public void setLiquidActual(int ml)
    {
        liquidActual = ml;
    }
    
    public int getLiquidActual()
    {
        return liquidActual;
    }
}
