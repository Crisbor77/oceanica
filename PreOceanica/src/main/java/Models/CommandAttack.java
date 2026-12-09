/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Cliente.Client;
import LogicaJuego.Casilla;
import LogicaJuego.EstadoCasilla;
import LogicaJuego.Luchador;
import LogicaJuego.Mapa;
import Servidor.ThreadServidor;
import java.lang.reflect.Method;
import java.util.List;
import javax.swing.JOptionPane;
import Servidor.Server;   // NUEVO



/**
 *
 * @author diego
 */
public class CommandAttack extends Command{
    private double multiplicadorDanio = 1.0;
    public double getMultiplicadorDanio() {
    return multiplicadorDanio;
}

public void setMultiplicadorDanio(double multiplicadorDanio) {
    this.multiplicadorDanio = multiplicadorDanio;
}
    public CommandAttack(String[] args) { // ATTACK <nombreLuchador> <ataque> <x> <y>
        super(CommandType.ATTACK, args);
        
    }

@Override
public void processForServer(ThreadServidor threadServidor) {
    // ATTACK siempre es de un jugador a otro, no broadcast
    this.setIsBroadcast(false);

    Server server = threadServidor.getServer();

    // 0) Si la partida ya terminó, no aceptar ataques
    if (server.isJuegoTerminado()) {
        enviarMensaje(threadServidor,
            "⛔ La partida ya ha terminado. No puedes seguir atacando.");
        return;
    }

    // 1) Verificar que el modo por turnos YA haya iniciado (ALL_READY ejecutado)
    if (!server.isJuegoPorTurnosIniciado()) {
        enviarMensaje(threadServidor,
            "⏳ El juego aún no ha iniciado en modo por turnos. " +
            "Espera a que todos estén READY (ALL_READY).");
        return;
    }

    // 2) Obtener el jugador al que le toca el turno
    ThreadServidor jugadorActual = server.getJugadorActual();
    if (jugadorActual == null) {
        enviarMensaje(threadServidor,
            "⚠️ Aún no se ha definido el jugador inicial. Espera a que el servidor inicie la partida.");
        return;
    }

    // Seguridad extra: si por alguna razón el jugador actual ya es perdedor, saltamos turno
    if (jugadorActual.isLoser) {
        server.siguienteTurno();
        jugadorActual = server.getJugadorActual();
    }

    // 3) Verificar si ES el turno de este jugador
    if (threadServidor != jugadorActual) {
        enviarMensaje(threadServidor,
            "⛔ No es tu turno. Le toca a: " + jugadorActual.name);
        return;
    }

    // 4) Validar que el comando tenga al menos el parámetro <objetivo>
    if (getParameters().length < 4) {
        enviarMensaje(threadServidor,
            "⚠️ Comando ATTACK incompleto. Uso: ATTACK <luchador> <ataque> <objetivo> ...");
        return;
    }

    // 5) Buscar el objetivo del ataque
    String nombreObjetivo = getParameters()[3];
    ThreadServidor objetivo = server.buscarThreadPorNombre(nombreObjetivo);

    if (objetivo != null && !objetivo.isLoser) {
        try {
            // Enviar SOLO al cliente objetivo el comando de ataque
            objetivo.objectSender.writeObject(this);
            objetivo.objectSender.flush();

            // Avisar al atacante que su ataque salió
            enviarMensaje(threadServidor, "✔️ Ataque enviado a " + nombreObjetivo);

            // 6) Avanzar turno (solo si el objetivo existía y no estaba perdido)
            server.siguienteTurno();
            ThreadServidor siguiente = server.getJugadorActual();

            if (siguiente != null) {
                // Avisar a todos de quién es ahora el turno
                for (ThreadServidor ts : server.getConnectedClients()) {
                    enviarMensaje(ts, "👉 Es el turno de: " + siguiente.name);
                }
            }

            return;
        } catch (Exception e) {
            System.out.println("Error enviando ataque: " + e.getMessage());
        }
    }

    // Si el objetivo no existe o ya está perdido
    enviarMensaje(threadServidor,
        "❌ El jugador " + nombreObjetivo + " no existe o ya está fuera de la partida.");
}



 @Override
public void processInClient(Client client) {
    String nombreAtaque = getParameters()[2];
    Mapa mapa = client.getMapa();
    double factor = getMultiplicadorDanio();
    if (factor <= 0) factor = 1.0;
        mapa.setMultiplicadorDanio(factor);


    // ---------- ATAQUES CON 4 PARÁMETROS ----------
    if (getParameters().length == 4) {
        switch (nombreAtaque) {
            case "releaseKraken": {
                Luchador falso = new LogicaJuego.RELEASE_THE_KRAKEN("NA", "NA", 0, 0, 0, 0);
                try {
                    Method metodoAtaque = falso.getClass().getMethod(nombreAtaque, Mapa.class);
                    metodoAtaque.invoke(falso, mapa);
                } catch (NoSuchMethodException e) {
                    client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
                } catch (Exception e) {
                    client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
                }
                client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
                client.getRefFrame().writeBitacora("Recibiste el ataque: " + nombreAtaque);

                verificarEstado(client);
                mapa.setMultiplicadorDanio(1.0);

                break;
            }
            
            //----------------------FISH TELEPATHY-----------------------------
            case "cardumen":
            case "sharkAttack":
            case "pulp": {
                Luchador falso = new LogicaJuego.FISH_TELEPATHY("NA", "NA", 0, 0, 0, 0);
                try {
                    Method metodoAtaque = falso.getClass().getMethod(
                            nombreAtaque, Mapa.class);
                    metodoAtaque.invoke(falso, mapa);
                } catch (NoSuchMethodException e) {
                    client.getRefFrame().writeMessage("⚠️ Error al ejecutar ataque FISH_TELEPATHY: " + e.getMessage());
                } catch (Exception e) {
                    client.getRefFrame().writeMessage("⚠️ Error al ejecutar ataque FISH_TELEPATHY: " + e.getMessage());
                }
                client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
                client.getRefFrame().writeBitacora("Recibiste el ataque: " + nombreAtaque);

                verificarEstado(client);
                mapa.setMultiplicadorDanio(1.0);

                break;
            }
        }
        return;
    }

 // ---------- ATAQUES CON 6 PARÁMETROS ----------
if (getParameters().length == 6) {
    switch (nombreAtaque) {
        // ======== RELEASE_THE_KRAKEN ========
        case "krakenBreath": {
            Luchador falso = new LogicaJuego.RELEASE_THE_KRAKEN("NA", "NA", 0, 0, 0, 0);
            int ejex = Integer.parseInt(getParameters()[4]);
            int ejey = Integer.parseInt(getParameters()[5]);
            try {
                Method metodoAtaque = falso.getClass().getMethod(
                        nombreAtaque, Mapa.class, int.class, int.class);
                metodoAtaque.invoke(falso, mapa, ejex, ejey);
            } catch (NoSuchMethodException e) {
                client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
            } catch (Exception e) {
                client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
            }
            client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
            client.getRefFrame().writeBitacora("Recibiste el ataque: " + nombreAtaque);

            verificarEstado(client);
            mapa.setMultiplicadorDanio(1.0);

            break;
        }

        // ======== UNDERSEA_FIRE ========
        case "volcanoRaising":
        case "volcanoExplosion":
        case "thermalRush": {
            Luchador falso = new LogicaJuego.UNDERSEA_FIRE("NA", "NA", 0, 0, 0, 0);
            int ejex = Integer.parseInt(getParameters()[4]);
            int ejey = Integer.parseInt(getParameters()[5]);
            try {
                Method metodoAtaque = falso.getClass().getMethod(
                        nombreAtaque, Mapa.class, int.class, int.class);
                metodoAtaque.invoke(falso, mapa, ejex, ejey);
            } catch (NoSuchMethodException e) {
                client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
            } catch (Exception e) {
                client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
            }
            client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
            client.getRefFrame().writeBitacora("Recibiste el ataque: " + nombreAtaque);
            
            verificarEstado(client);
            mapa.setMultiplicadorDanio(1.0);

            break;
        }

        // ======== POSEIDON_TRIDENT ========
        case "controlKraken": {
            Luchador falso = new LogicaJuego.POSEIDON_TRIDENT("NA", "NA", 0, 0, 0, 0);
            int ejex = Integer.parseInt(getParameters()[4]);
            int ejey = Integer.parseInt(getParameters()[5]);
            try {
                Method metodoAtaque = falso.getClass().getMethod(
                        nombreAtaque, Mapa.class, int.class, int.class);
                metodoAtaque.invoke(falso, mapa, ejex, ejey);
            } catch (NoSuchMethodException e) {
                client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
            } catch (Exception e) {
                client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
            }
            client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
            client.getRefFrame().writeBitacora("Recibiste el ataque: " + nombreAtaque);
            
            verificarEstado(client);
            mapa.setMultiplicadorDanio(1.0);

            break;
        }    

        // ======== THUNDERS_UNDER_THE_SEA ========
        case "thunderRain":
        case "poseidonThunders":
        case "eelAttack": {
            Luchador falso = new LogicaJuego.THUNDERS_UNDER_THE_SEA("NA", "NA", 0, 0, 0, 0);
            int ejex = Integer.parseInt(getParameters()[4]);
            int ejey = Integer.parseInt(getParameters()[5]);
            try {
                Method metodoAtaque = falso.getClass().getMethod(
                        nombreAtaque, Mapa.class, int.class, int.class);
                metodoAtaque.invoke(falso, mapa, ejex, ejey);
            } catch (NoSuchMethodException e) {
                client.getRefFrame().writeMessage("⚠️ Error al ejecutar ataque THUNDERS_UNDER_THE_SEA: " + e.getMessage());
            } catch (Exception e) {
                client.getRefFrame().writeMessage("⚠️ Error al ejecutar ataque THUNDERS_UNDER_THE_SEA: " + e.getMessage());
            }
            client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
            client.getRefFrame().writeBitacora("Recibiste el ataque: " + nombreAtaque);
            
            verificarEstado(client);
            mapa.setMultiplicadorDanio(1.0);

            break;
        }

        // ======== WAVES_CONTROL ========
        case "swirlRaising":
        case "sendHumanGarbage":
        case "radioactiveRush": {
            Luchador falso = new LogicaJuego.WAVES_CONTROL("NA", "NA", 0, 0, 0, 0);
            int ejex = Integer.parseInt(getParameters()[4]);
            int ejey = Integer.parseInt(getParameters()[5]);
            try {
                Method metodoAtaque = falso.getClass().getMethod(
                        nombreAtaque, Mapa.class, int.class, int.class);
                metodoAtaque.invoke(falso, mapa, ejex, ejey);
            } catch (NoSuchMethodException e) {
                client.getRefFrame().writeMessage("⚠️ Error al ejecutar ataque WAVES_CONTROL: " + e.getMessage());
            } catch (Exception e) {
                client.getRefFrame().writeMessage("⚠️ Error al ejecutar ataque WAVES_CONTROL: " + e.getMessage());
            }
            client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
            client.getRefFrame().writeBitacora("Recibiste el ataque: " + nombreAtaque);
            
            verificarEstado(client);
            mapa.setMultiplicadorDanio(1.0);

            break;
        }
    }
    return;
}

// ---------- ATAQUES CON 7 PARÁMETROS (THREE NUMBERS) ----------


    if (getParameters().length == 7) {
        switch (nombreAtaque) {
            case "threeNumbers": {
                Luchador falso = new LogicaJuego.POSEIDON_TRIDENT("NA", "NA", 0, 0, 0, 0);
                int n1 = Integer.parseInt(getParameters()[4]);
                int n2 = Integer.parseInt(getParameters()[5]);
                int n3 = Integer.parseInt(getParameters()[6]);

                String input = JOptionPane.showInputDialog(
                    client.getRefFrame(),
                    "¡Ataque THREE NUMBERS!\n" +
                    "El enemigo te envió 3 números entre 0 y 9.\n" +
                    "Escribe tus 3 números (0–9) separados por espacios:"
                );

                if (input == null) {
                    client.getRefFrame().writeMessage("Has cancelado tu respuesta. No ocurre nada.");
                    return;
                }

                String[] partes = input.trim().split("\\s+");
                if (partes.length != 3) {
                    client.getRefFrame().writeMessage("Respuesta inválida (deben ser 3 números). No ocurre nada.");
                    return;
                }

                try {
                    int g1 = Integer.parseInt(partes[0]);
                    int g2 = Integer.parseInt(partes[1]);
                    int g3 = Integer.parseInt(partes[2]);

                    if (g1 < 0 || g1 > 9 || g2 < 0 || g2 > 9 || g3 < 0 || g3 > 9) {
                        client.getRefFrame().writeMessage("Respuesta inválida (solo 0–9). No ocurre nada.");
                        return;
                    }

                    boolean acierta =
                            (g1 == n1 || g1 == n2 || g1 == n3 ||
                             g2 == n1 || g2 == n2 || g2 == n3 ||
                             g3 == n1 || g3 == n2 || g3 == n3);

                    if (acierta) {
                        int producto = n1 * n2 * n3;
                        client.getRefFrame().writeMessage(
                            "¡Acertaste al menos un número! Se explotan hasta " + producto + " casillas."
                        );
                        try {
                            Method metodoAtaque = falso.getClass()
                                    .getMethod("threeNumbers", Mapa.class, int.class, int.class, int.class);
                            metodoAtaque.invoke(falso, mapa, n1, n2, n3);
                            client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
                            client.getRefFrame().writeBitacora("Recibiste el ataque: " + nombreAtaque);
                            
                            verificarEstado(client);
                            mapa.setMultiplicadorDanio(1.0);

                        } catch (NoSuchMethodException e) {
                            client.getRefFrame().writeMessage("⚠️ Error al ejecutar THREE NUMBERS: " + e.getMessage());
                        } catch (Exception e) {
                            client.getRefFrame().writeMessage("⚠️ Error al ejecutar THREE NUMBERS: " + e.getMessage());
                        }
                    } else {
                        client.getRefFrame().writeMessage("No acertaste ningún número. No explota nada.");
                    }

                } catch (NumberFormatException e) {
                    client.getRefFrame().writeMessage("Respuesta inválida. No ocurre nada.");
                }
                break;
            }
        }
        return;
    }

    // ---------- ATAQUES CON 10 PARÁMETROS ----------
    if (getParameters().length == 10) {
        switch (nombreAtaque) {
            case "tentaculos": {
                Luchador falso = new LogicaJuego.RELEASE_THE_KRAKEN("NA", "NA", 0, 0, 0, 0);
                int ejex1 = Integer.parseInt(getParameters()[4]);
                int ejey1 = Integer.parseInt(getParameters()[5]);
                int ejex2 = Integer.parseInt(getParameters()[6]);
                int ejey2 = Integer.parseInt(getParameters()[7]);
                int ejex3 = Integer.parseInt(getParameters()[8]);
                int ejey3 = Integer.parseInt(getParameters()[9]);
                try {
                    Method metodoAtaque = falso.getClass().getMethod(
                            nombreAtaque, Mapa.class, int.class, int.class, int.class, int.class, int.class, int.class);
                    metodoAtaque.invoke(falso, mapa, ejex1, ejey1, ejex2, ejey2, ejex3, ejey3);
                } catch (NoSuchMethodException e) {
                    client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
                } catch (Exception e) {
                    client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
                }
                client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
                client.getRefFrame().writeBitacora("Recibiste el ataque: " + nombreAtaque);
                
                verificarEstado(client);
                mapa.setMultiplicadorDanio(1.0);

                break;
            }
            case "threeLines": {
                Luchador falso = new LogicaJuego.POSEIDON_TRIDENT("NA", "NA", 0, 0, 0, 0);
                int ejex1 = Integer.parseInt(getParameters()[4]);
                int ejey1 = Integer.parseInt(getParameters()[5]);
                int ejex2 = Integer.parseInt(getParameters()[6]);
                int ejey2 = Integer.parseInt(getParameters()[7]);
                int ejex3 = Integer.parseInt(getParameters()[8]);
                int ejey3 = Integer.parseInt(getParameters()[9]);
                try {
                    Method metodoAtaque = falso.getClass().getMethod(
                            nombreAtaque, Mapa.class, int.class, int.class, int.class, int.class, int.class, int.class);
                    metodoAtaque.invoke(falso, mapa, ejex1, ejey1, ejex2, ejey2, ejex3, ejey3);
                } catch (NoSuchMethodException e) {
                    client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
                } catch (Exception e) {
                    client.getRefFrame().writeMessage("⚠️ Error al ejecutar el ataque: " + e.getMessage());
                }
                client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
                client.getRefFrame().writeBitacora("Recibiste el ataque: " + nombreAtaque);
                
                verificarEstado(client);
                mapa.setMultiplicadorDanio(1.0);

                break;
            }
        }
    }
}
    private void verificarEstado(Client client) {

    Mapa mapa = client.getMapa();
    List<Luchador> luchadores = client.getLuchadoresAgregadosPantalla();

    if (luchadores.size() != 3) return;

    int[] totalCasillas = new int[3];
    int[] casillasVivas = new int[3];

    int filas = mapa.getFilas();
    int columnas = mapa.getColumnas();

    int casillasTotalesMapa = 0;
    int casillasVivasMapa = 0;

    // Recorrer el mapa casilla por casilla
    for (int f = 0; f < filas; f++) {
        for (int c = 0; c < columnas; c++) {

            Casilla casilla = mapa.getCasilla(f, c);
            if (casilla == null) continue;

            casillasTotalesMapa++;

            if (casilla.getEstado() != EstadoCasilla.DESTRUIDA) {
                casillasVivasMapa++;
            }

            // Solo si tiene propietario
            if (casilla.getPropietario() == null) continue;

            for (int i = 0; i < 3; i++) {
                if (casilla.getPropietario().equals(luchadores.get(i))) {

                    totalCasillas[i]++;

                    if (casilla.getEstado() != EstadoCasilla.DESTRUIDA) {
                        casillasVivas[i]++;
                    }
                }
            }
        }
    }

    // Calcular porcentajes individuales
    int[] porcentajes = new int[3];

    for (int i = 0; i < 3; i++) {
        if (totalCasillas[i] > 0) {
            porcentajes[i] = (int) Math.round((casillasVivas[i] * 100.0) / totalCasillas[i]);
        } else {
            porcentajes[i] = 0;
        }
    }

    // Calcular vida total (porcentaje total de casillas vivas del mapa)
    int vidaTotal = (int) Math.round((casillasVivasMapa * 100.0) / casillasTotalesMapa);

    // Llamar al método del frame
    client.getRefFrame().writeEstado(
        vidaTotal,
        porcentajes[0],
        porcentajes[1],
        porcentajes[2]
    );
        // --------- DETECTAR DERROTA Y AVISAR AL SERVER ---------
        boolean todosMuertos = true;
        for (int i = 0; i < 3; i++) {
            if (porcentajes[i] > 0) {
                todosMuertos = false;
                break;
            }
        }

        if (todosMuertos) {
            client.getRefFrame().writeMessage(
                "💀 Todos tus luchadores han sido derrotados. Has perdido."
            );
            try {
                CommandLose loseCmd = new CommandLose(
                    new String[]{"LOSE", client.getName()}
                );
                client.getObjectSender().writeObject(loseCmd);
                client.getObjectSender().flush();
            } catch (Exception e) {
                client.getRefFrame().writeMessage(
                    "⚠️ Error notificando derrota al servidor: " + e.getMessage()
                );
            }
        }
    }



    
    //Metodo envia mensajes de servidor a frame de cliente
    private void enviarMensaje(ThreadServidor ts, String texto) {
        try {
            CommandMessage msg = new CommandMessage(
                new String[]{"MESSAGE", texto}
            );
            ts.objectSender.writeObject(msg);
            ts.objectSender.flush();
        } catch (Exception e) {
            System.out.println("Error enviando mensaje: " + e.getMessage());
        }
    } 
}
