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
public class THUNDERS_UNDER_THE_SEA extends Luchador {
    
    private Random random = new Random();
    
    public THUNDERS_UNDER_THE_SEA(String nombre, String imagen, int porcentajeCivilizacion,
                                   int poder, int resistencia, int sanidad) {
        super(nombre, imagen, porcentajeCivilizacion, poder, resistencia, sanidad,
                GrupoAtaque.THUNDERS_UNDER_THE_SEA);
    }

    /**
     * Thunder rain:
     * Lluvia de 100 rayos. Cada rayo cae en una casilla aleatoria
     * y hace entre 10% y 20% de daño a esa casilla.
     */
    public void thunderRain(Mapa mapa, int ejex, int ejey) {
        if (mapa == null) return;

        for (int i = 0; i < 100; i++) {
            int fila = random.nextInt(mapa.getFilas());      // 0..filas-1
            int col  = random.nextInt(mapa.getColumnas());   // 0..columnas-1
            double dano = 10 + random.nextInt(11);           // 10..20 %

            mapa.daniarCasilla(fila, col, dano);
        }

        mapa.mostrarMapa();
    }

    /**
     * Poseidon thunders:
     * Crea entre 5 y 10 rayos. Cada rayo genera una onda de destrucción
     * con radio entre 2 y 10 casillas, dañando el área al 100%.
     */
    public void poseidonThunders(Mapa mapa, int ejex, int ejey) {
        if (mapa == null) return;

        int cantidadRayos = 5 + random.nextInt(6);  // 5..10

        for (int i = 0; i < cantidadRayos; i++) {
            int fila  = random.nextInt(mapa.getFilas());
            int col   = random.nextInt(mapa.getColumnas());
            int radio = 2 + random.nextInt(9);      // 2..10

            mapa.daniarArea(fila, col, radio, 100); // 100% de daño en el área
        }

        mapa.mostrarMapa();
    }

    /**
     * Eel attack:
     * Entre 25 y 100 anguilas. Cada anguila ataca una casilla aleatoria
     * y lanza entre 1 y 10 descargas. Cada descarga daña un 10% la casilla.
     * (10 descargas = 100% de daño)
     */
    public void eelAttack(Mapa mapa, int ejex, int ejey) {
        if (mapa == null) return;

        int anguilas = 25 + random.nextInt(76); // 25..100

        for (int i = 0; i < anguilas; i++) {
            int fila = random.nextInt(mapa.getFilas());
            int col  = random.nextInt(mapa.getColumnas());

            int descargas = 1 + random.nextInt(10); // 1..10
            double danoTotal = descargas * 10;      // 10% por descarga

            mapa.daniarCasilla(fila, col, danoTotal);
        }

        mapa.mostrarMapa();
    }
}


