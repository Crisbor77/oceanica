/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaJuego;

/**
 *
 * @author crisb
 */
public class RELEASE_THE_KRAKEN extends Luchador {
    
    public RELEASE_THE_KRAKEN(String nombre, String imagen, int porcentajeCivilizacion,
                               int poder, int resistencia, int sanidad) {
        super(nombre, imagen, porcentajeCivilizacion, poder, resistencia, sanidad,
                GrupoAtaque.RELEASE_THE_KRAKEN);
    }
    
    //Se escogen 3 casillas (ocupa mas parametros)
    public void tentaculos(Mapa mapa, int ejex1, int ejey1, int ejex2, int ejey2
                                , int ejex3, int ejey3) {
        if(mapa.enRango(ejex1, ejey1) && mapa.enRango(ejex2, ejey2) && mapa.enRango(ejex3, ejey3)){
            mapa.daniarArea(ejex1, ejey1, 1, 100);
            mapa.daniarArea(ejex2, ejey2, 1, 100);
            mapa.daniarArea(ejex3, ejey3, 1, 100);
        }
        mapa.mostrarMapa();
    }
    
    //FUNCIONAL
    public void krakenBreath(Mapa mapa, int ejex, int ejey) {

        // 1 = arriba, 2 = derecha, 3 = abajo, 4 = izquierda
        int direccion = 1 + (int)(Math.random() * 4);

        // Movimientos en x,y para cada dirección
        //Se usa la direccion como indice
        int[] direccionX = {0, -1, 0, 1, 0};
        int[] direccionY = {0, 0, 1, 0, -1};

        // Distancia aleatoria 1–8
        int limite = 1 + (int)(Math.random() * 8);

        for (int i = 1; i <= limite; i++) {
            
            //Calcula posicion de las casillas
            int casillaX = ejex + direccionX[direccion] * i;
            int casillaY = ejey + direccionY[direccion] * i;

            // Salir si se sale del mapa
            if (!mapa.enRango(casillaX, casillaY))
                break;
            mapa.getCasilla(casillaX, casillaY).recibirDanio(100);
        }
        mapa.mostrarMapa();
    }
    
    //Aparece en un punto del mapa (aparentemente aleatorio) y ataca un rango de 1 a 9 (ocupa menos parametros)
    public void releaseKraken(Mapa mapa) {
        int radio = 1 + (int)(Math.random() * 9);

        // FIX: usar rangos 0..filas-1 y 0..columnas-1
        int casillaX = (int)(Math.random() * mapa.getFilas());      // 0..filas-1
        int casillaY = (int)(Math.random() * mapa.getColumnas());   // 0..columnas-1

        if (mapa.enRango(casillaX, casillaY)) { // por seguridad, aunque ya debe cumplirse
            mapa.daniarArea(casillaX, casillaY, radio, 100);
        }
        mapa.mostrarMapa();
    }

}
