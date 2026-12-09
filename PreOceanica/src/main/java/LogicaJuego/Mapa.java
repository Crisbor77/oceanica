/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaJuego;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 *
 * @author crisb
 */
public class Mapa {
    private final int filas = 20;
    private final int columnas = 30;
    private Casilla[][] casillas;
    private Random random = new Random();
    private double multiplicadorDanio = 1.0;

    public Mapa() {
        casillas = new Casilla[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                casillas[i][j] = new Casilla();
            }
        }
    }

    // Asigna casillas a cada luchador según su porcentaje de civilización
    public void asignarCasillasALuchadores(List<Luchador> luchadores) {
        int totalCasillas = filas * columnas;
        List<int[]> posicionesDisponibles = new ArrayList<>();

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                posicionesDisponibles.add(new int[]{i, j});
            }
        }
        Collections.shuffle(posicionesDisponibles);

        for (Luchador l : luchadores) {
            int cantidad = (int) (totalCasillas * (l.porcentajeCivilizacion / 100.0));
            for (int k = 0; k < cantidad && !posicionesDisponibles.isEmpty(); k++) {
                int[] pos = posicionesDisponibles.remove(0);
                Casilla c = casillas[pos[0]][pos[1]];
                c.asignarPropietario(l);
            }
        }
    }

    // Aplica daño a una casilla específica
public void daniarCasilla(int fila, int columna, double porcentaje) {
    if (enRango(fila, columna)) {
        casillas[fila][columna].recibirDanio(porcentaje * multiplicadorDanio);
    }
}


    // Sana una casilla específica
    public void sanarCasilla(int fila, int columna, double porcentaje) {
        if (enRango(fila, columna)) {
            casillas[fila][columna].sanar(porcentaje);
        }
    }

    // Aplica daño en un área circular
    public void daniarArea(int centroFila, int centroCol, int radio, double porcentaje) {
        for (int i = -radio; i <= radio; i++) {
            for (int j = -radio; j <= radio; j++) {
                int f = centroFila + i;
                int c = centroCol + j;
                if (enRango(f, c) && Math.sqrt(i*i + j*j) <= radio) {
                    casillas[f][c].recibirDanio(porcentaje * multiplicadorDanio);
                }

            }
        }
    }
    
    public void AreaVolcan(int centroFila, int centroCol, int radio, double porcentaje) {
        for (int i = -radio; i <= radio; i++) {
            for (int j = -radio; j <= radio; j++) {
                int f = centroFila + i;
                int c = centroCol + j;
                if (enRango(f, c) && Math.sqrt(i*i + j*j) <= radio) {
                    casillas[f][c].setVolcan(true);
                    casillas[f][c].recibirDanio(porcentaje * multiplicadorDanio);

                }
            }
        }
    }
    public void calentarArea(int centroFila, int centroCol, int radio, double porcentaje) {
        for (int i = -radio; i <= radio; i++) {
            for (int j = -radio; j <= radio; j++) {
                int f = centroFila + i;
                int c = centroCol + j;
                if (enRango(f, c) && Math.sqrt(i*i + j*j) <= radio) {
                if (!casillas[f][c].isVolcan()){
                    casillas[f][c].recibirDanio(porcentaje * multiplicadorDanio);
                }

                }
            }
        }
    }


    // Aplica daño aleatorio a N casillas
    public void daniarAleatorio(int n, double porcentaje) {
        for (int i = 0; i < n; i++) {
            int fila = random.nextInt(filas);
            int columna = random.nextInt(columnas);
            casillas[fila][columna].recibirDanio(porcentaje * multiplicadorDanio);

        }
    }

    // Devuelve una casilla del mapa
    public Casilla getCasilla(int fila, int columna) {
        if (enRango(fila, columna)) return casillas[fila][columna];
        return null;
    }

    // Verifica si una posición está dentro del mapa
    public boolean enRango(int fila, int columna) {
        return fila >= 0 && fila < filas && columna >= 0 && columna < columnas;
    }

    // Calcula el promedio de vida de todas las casillas
    public double getVidaPromedio() {
        double totalVida = 0;
        int totalCasillas = filas * columnas;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                totalVida += casillas[i][j].getVida();
            }
        }
        return totalVida / totalCasillas;
    }

    public double getMultiplicadorDanio() {
    return multiplicadorDanio;
}
    // Imprime el mapa simplificado
    public void mostrarMapa() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(casillas[i][j]);
            }
            System.out.println();
        }
        System.out.println("O = viva, - = dañada, X = destruida");
    }
    
    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
    
    
    public void setMultiplicadorDanio(double multiplicadorDanio) {
    this.multiplicadorDanio = multiplicadorDanio;
}

}
