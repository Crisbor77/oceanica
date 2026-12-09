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
public class WAVES_CONTROL extends Luchador {

    private Random random = new Random();

    public WAVES_CONTROL(String nombre, String imagen, int porcentajeCivilizacion,
                         int poder, int resistencia, int sanidad) {
        super(nombre, imagen, porcentajeCivilizacion, poder, resistencia, sanidad,
                GrupoAtaque.WAVES_CONTROL);
    }

    /**
     * Swirl raising:
     * se crea un remolino en una casilla (ejex, ejey) con radio aleatorio 2–10.
     * Destruye todas las casillas que ocupa (100% de daño) y marca remolino vivo.
     */
    public void swirlRaising(Mapa mapa, int ejex, int ejey) {
        if (!mapa.enRango(ejex, ejey)) {
            return;
        }

        int radio = 2 + random.nextInt(9); // 2..10

        // Centro del remolino
        Casilla centro = mapa.getCasilla(ejex, ejey);
        centro.setRemolino(true);
        centro.setRadioRemolino(radio);
        centro.agregarEvento("Se creó un remolino con radio " + radio);

        // Destruir todas las casillas dentro del radio (círculo)
        for (int dx = -radio; dx <= radio; dx++) {
            for (int dy = -radio; dy <= radio; dy++) {
                int f = ejex + dx;
                int c = ejey + dy;
                if (!mapa.enRango(f, c)) continue;

                double dist = Math.sqrt(dx * dx + dy * dy);
                if (dist <= radio) {
                    Casilla cas = mapa.getCasilla(f, c);
                    cas.setRemolino(true);      // el remolino ocupa esta casilla
                    cas.recibirDanio(100.0);    // la destruye
                    cas.agregarEvento("Remolino arrasó esta casilla.");
                }
            }
        }

        mapa.mostrarMapa();
    }

    /**
     * Send human garbage:
     * se selecciona un remolino existente (ejex, ejey).
     * Toma su radio R y genera 10*R toneladas de basura en casillas aleatorias.
     * Cada tonelada daña 25% la casilla; 50% prob de que la tonelada sea radioactiva.
     */
    public void sendHumanGarbage(Mapa mapa, int ejex, int ejey) {
        if (!mapa.enRango(ejex, ejey)) {
            return;
        }

        Casilla centro = mapa.getCasilla(ejex, ejey);
        if (!centro.isRemolino()) {
            centro.agregarEvento("Intento de enviar basura sin remolino en (" + ejex + "," + ejey + ")");
            return;
        }

        int radio = centro.getRadioRemolino();
        if (radio <= 0) radio = 2; // fallback por si acaso

        int toneladas = 10 * radio;

        for (int i = 0; i < toneladas; i++) {
            int f = random.nextInt(mapa.getFilas());
            int c = random.nextInt(mapa.getColumnas());
            Casilla cas = mapa.getCasilla(f, c);

            // Cada tonelada daña 25% la casilla
            cas.recibirDanio(25.0);

            // 50% de probabilidad de ser radioactiva
            boolean esRadioactiva = random.nextBoolean();
            cas.agregarBasura(esRadioactiva);
        }

        mapa.mostrarMapa();
    }

    /**
     * Radioactive rush:
     * activa toda la basura radioactiva del mapa por entre 1–10 segundos.
     * Cada segundo, cada tonelada radioactiva hace 10% de daño a su casilla.
     */
    public void radioactiveRush(Mapa mapa, int ejex, int ejey) {
        // Nota: ejex, ejey no se usan realmente; se activa TODO el mapa.
        int segundos = 1 + random.nextInt(10); // 1..10

        new Thread(() -> {
            for (int s = 0; s < segundos; s++) {
                for (int f = 0; f < mapa.getFilas(); f++) {
                    for (int c = 0; c < mapa.getColumnas(); c++) {
                        Casilla cas = mapa.getCasilla(f, c);
                        if (cas.isRadioactiva() && cas.getToneladasRadioactivas() > 0) {
                            double dano = 10.0 * cas.getToneladasRadioactivas();
                            cas.recibirDanio(dano);
                            cas.agregarEvento("Descarga radioactiva de " + dano + "% en segundo " + (s+1));
                        }
                    }
                }
                try {
                    Thread.sleep(1000); // 1 segundo
                } catch (InterruptedException e) {}
            }
        }).start();

        mapa.mostrarMapa();
    }
}

