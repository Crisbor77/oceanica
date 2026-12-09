/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Models;

/**
 *
 * @author diego
 */
public enum CommandType {
    ATTACK (6),  //attack luchador ataque objetivo 4 5
    MESSAGE (2), //message hola a todos
    PRIVATE_MESSAGE(3), //private Andres hola andres
    GIVEUP (1), //giveup
    NAME (2),
    FIGHTER (8), //fighter nombre url_imagen porcentaje grupo poder resistencia sanidad
    SELECT (2), //select nombreDeLuchador
    READY (0),
    ALL_READY(0),
    LOSE(1),
    GAME_OVER(1),
    HEAL(2),    
    FORCE(2),  
    SHIELD(2);  
    //.. AGREGARÍAN MÁS TIPOS DE COMANDO
    
    
    private int requiredParameters;

    private CommandType(int requiredParameters) {
        this.requiredParameters = requiredParameters;
    }

    public int getRequiredParameters() {
        return requiredParameters;
    }
}
