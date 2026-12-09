/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaJuego;

/**
 *
 * @author crisb
 */
public class UNDERSEA_FIRE extends Luchador {
    
        public UNDERSEA_FIRE(String nombre, String imagen, int porcentajeCivilizacion,
                          int poder, int resistencia, int sanidad) {
        super(nombre, imagen, porcentajeCivilizacion, poder, resistencia, sanidad,
                GrupoAtaque.UNDERSEA_FIRE);
    }

    public void volcanoRaising(Mapa mapa, int ejex, int ejey) {
        if (mapa.enRango(ejex, ejey) && !mapa.getCasilla(ejex, ejey).isVolcan()){
            mapa.AreaVolcan(ejex, ejey, 5, 100);
        }
        mapa.mostrarMapa();
    }
    
    public void volcanoExplosion(Mapa mapa, int ejex, int ejey) {
        if (mapa.enRango(ejex, ejey) && mapa.getCasilla(ejex, ejey).isVolcan()){
            int numCasillas = 1 + (int)(Math.random() * 3);
            int contador = 0;
            while (contador < numCasillas){
                int casillaX = (int)(Math.random() * 20);
                int casillaY = (int)(Math.random() * 30);

                if (mapa.enRango(casillaX, casillaY)){
                    mapa.daniarArea(casillaX, casillaY, 5, 20);
                }
                contador++;
            }
        }
        mapa.mostrarMapa();
    }
    
    public void thermalRush(Mapa mapa, int ejex, int ejey) {
        if (mapa.enRango(ejex, ejey) && mapa.getCasilla(ejex, ejey).isVolcan()){
            int radio = 10;
            int danoVolcan = 5; // ejemplo
            int segundos = 5 + (int)(Math.random() * 2); // 5 o 6

            new Thread(() -> {
                for (int i = 0; i < segundos; i++) {

                    mapa.calentarArea(ejex, ejey, radio, danoVolcan);

                    try {
                        Thread.sleep(1000); // 1 segundo
                    } catch (InterruptedException e) {}
                }
            }).start();
        }
        mapa.mostrarMapa();
    }
}
