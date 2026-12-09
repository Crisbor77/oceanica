/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaJuego;

import java.util.Random;

/**
 *
 * @author crisb
 */
public class FISH_TELEPATHY extends Luchador{
    
    private final Random random = new Random();
    
    public FISH_TELEPATHY(String nombre, String imagen, int porcentajeCivilizacion,
                           int poder, int resistencia, int sanidad) {
        super(nombre, imagen, porcentajeCivilizacion, poder, resistencia, sanidad,
                GrupoAtaque.FISH_TELEPATHY);
    }

    /**
     * CARDUMEN
     * Crea entre 100 y 300 peces, cada pez ataca
     * una casilla aleatoria del mapa y la daña 33%.
     */
    public void cardumen(Mapa mapa) {
        int peces = 100 + random.nextInt(201); // 100..300
        mapa.daniarAleatorio(peces, 33);
        mapa.mostrarMapa();
    }
    
    /**
     * SHARK ATTACK
     * Desde cada esquina del mapa se genera un radio de 1–10 casillas
     * que destruye las casillas dentro de ese radio (100% de daño).
     */
    public void sharkAttack(Mapa mapa) {
        int maxFila = mapa.getFilas() - 1;
        int maxCol = mapa.getColumnas() - 1;

        int[][] esquinas = {
            {0, 0},
            {0, maxCol},
            {maxFila, 0},
            {maxFila, maxCol}
        };

        for (int[] esquina : esquinas) {
            int radio = 1 + random.nextInt(10); // 1..10
            mapa.daniarArea(esquina[0], esquina[1], radio, 100);
        }

        mapa.mostrarMapa();
    }
    
    /**
     * PULP
     * Se generan entre 20 y 50 pulpos, cada uno con 8 tentáculos.
     * Cada tentáculo golpea una casilla aleatoria con 25% de daño.
     * Si a una casilla le caen ≥4 tentáculos, acumula 100% de daño y se destruye.
     */
    public void pulp(Mapa mapa) {
        int pulpos = 20 + random.nextInt(31); // 20..50
        int tentaculos = pulpos * 8;          // 160..400 tentáculos

        mapa.daniarAleatorio(tentaculos, 25);
        mapa.mostrarMapa();
    }
}
