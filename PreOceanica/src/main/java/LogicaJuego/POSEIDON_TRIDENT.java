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
public class POSEIDON_TRIDENT extends Luchador{
    
    private final Random random = new Random();
    
    public POSEIDON_TRIDENT(String nombre, String imagen, int porcentajeCivilizacion,
                             int poder, int resistencia, int sanidad) {
        super(nombre, imagen, porcentajeCivilizacion, poder, resistencia, sanidad,
                GrupoAtaque.POSEIDON_TRIDENT);
    }
    
    /**
     * THREE LINES
     * Desde (ejex, ejey) lanza 3 "rayos" en direcciones aleatorias
     * (arriba / derecha / abajo / izquierda), cada uno con alcance 1–4 casillas.
     * Cada casilla impactada recibe 100% de daño.
     */
    public void threeLines(Mapa mapa, int ejex1, int ejey1, int ejex2, 
                                int ejey2, int ejex3, int ejey3) {

    // 1 = arriba, 2 = derecha, 3 = abajo, 4 = izquierda
    int[] dx = {0, -1, 0, 1, 0};
    int[] dy = {0,  0, 1, 0,-1};

    // Agrupamos las 3 casillas recibidas
    int[][] coords = {
        {ejex1, ejey1},
        {ejex2, ejey2},
        {ejex3, ejey3}
    };

    for (int c = 0; c < 3; c++) {
        int ejex = coords[c][0];
        int ejey = coords[c][1];

        if (!mapa.enRango(ejex, ejey)) {
            continue;
        }

        int direccion = 1 + random.nextInt(4);  // solo 1 dirección por casilla
        int alcance   = 1 + random.nextInt(4);  // 1..4

        for (int i = 1; i <= alcance; i++) {
            int x = ejex + dx[direccion] * i;
            int y = ejey + dy[direccion] * i;

            if (!mapa.enRango(x, y)) {
                break;
            }
            mapa.getCasilla(x, y).recibirDanio(100);
        }
    }
    mapa.mostrarMapa();
}
    
    /**
     * THREE NUMBERS
     * Explota N casillas aleatorias, donde N = n1 * n2 * n3
     * (limitado al total de casillas del mapa).
     * La lógica de "acertar o no" la hacemos en CommandAttack.
     */
    public void threeNumbers(Mapa mapa, int n1, int n2, int n3) {
        int producto = n1 * n2 * n3;
        if (producto <= 0) return;

        int maxCasillas = mapa.getFilas() * mapa.getColumnas();
        int cantidad = Math.min(producto, maxCasillas);

        mapa.daniarAleatorio(cantidad, 100);
        mapa.mostrarMapa();
    }
    
    /**
     * CONTROL THE KRAKEN
     * El jugador escoge (ejex, ejey) y se genera un radio aleatorio 1–9
     * que destruye un área circular de 100% de daño.
     */
    public void controlKraken(Mapa mapa, int ejex, int ejey) {
        if (!mapa.enRango(ejex, ejey)) return;

        int radio = 1 + random.nextInt(9); // 1–9
        mapa.daniarArea(ejex, ejey, radio, 100);
        mapa.mostrarMapa();
    }
}



