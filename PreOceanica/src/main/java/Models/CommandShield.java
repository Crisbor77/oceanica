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
import Servidor.Server;
import Servidor.ThreadServidor;

public class CommandShield extends Command {

    public CommandShield(String[] args) {
        super(CommandType.SHIELD, args);
    }

    @Override
    public void processForServer(ThreadServidor threadServidor) {
        this.setIsBroadcast(false);
        Server server = threadServidor.getServer();

        if (server.isJuegoTerminado()) {
            enviarMensaje(threadServidor,
                    "⛔ La partida ya ha terminado. No puedes usar SHIELD.");
            return;
        }

        if (!server.hayOrdenTurnos()) {
            enviarMensaje(threadServidor,
                    "⏳ El juego aún no ha iniciado. Espera a ALL_READY.");
            return;
        }

        ThreadServidor jugadorActual = server.getJugadorActual();
        if (threadServidor != jugadorActual) {
            enviarMensaje(threadServidor,
                    "⏳ No es tu turno. Le toca a: " + jugadorActual.name);
            return;
        }

        try {
            threadServidor.objectSender.writeObject(this);
            threadServidor.objectSender.flush();
        } catch (Exception e) {
            System.out.println("Error enviando SHIELD: " + e.getMessage());
        }

        server.siguienteTurno();
        ThreadServidor siguiente = server.getJugadorActual();
        for (ThreadServidor ts : server.getConnectedClients()) {
            enviarMensaje(ts, "👉 Es el turno de: " + siguiente.name);
        }
    }

    @Override
    public void processInClient(Client client) {
        if (getParameters().length < 2) return;

        String nombreLuchador = getParameters()[1];
        Luchador luchador = client.buscarLuchadorSeleccionado(nombreLuchador);

        if (luchador == null) {
            client.getRefFrame().writeMessage(
                    "SHIELD: luchador " + nombreLuchador + " no está seleccionado.");
            return;
        }

        Mapa mapa = client.getMapa();
        if (mapa == null) {
            client.getRefFrame().writeMessage("SHIELD: aún no tienes mapa asignado.");
            return;
        }

        int resistencia = luchador.getResistencia(); // 50, 75 o 100
        // Protección = reduce el daño en ese porcentaje
        double factorDefensa = 1.0 - (resistencia / 100.0); // 50->0.5, 75->0.25, 100->0

        int filas = mapa.getFilas();
        int cols  = mapa.getColumnas();
        int casillasProtegidas = 0;

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < cols; c++) {
                Casilla cas = mapa.getCasilla(f, c);
                if (cas == null) continue;

                if (luchador.equals(cas.getPropietario())
                        && cas.getEstado() == EstadoCasilla.DANADA) {
                    cas.activarEscudo(factorDefensa, 1); // protege el próximo ataque
                    casillasProtegidas++;
                }
            }
        }

        client.getRefFrame().writeMessage(
                "🛡 " + luchador.getNombre() + " usa SHIELD y protege "
                        + casillasProtegidas + " casillas dañadas. "
                        + "El próximo ataque hará solo " + (int)(100 * factorDefensa) + "% del daño.");
        client.getRefFrame().writeBitacora("🛡 " + luchador.getNombre() + " usa SHIELD y protege "
                        + casillasProtegidas + " casillas dañadas. ");

        mapa.mostrarMapa();
        client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
    }

    private void enviarMensaje(ThreadServidor ts, String texto) {
        try {
            CommandMessage msg = new CommandMessage(new String[]{"MESSAGE", texto});
            ts.objectSender.writeObject(msg);
            ts.objectSender.flush();
        } catch (Exception e) {
            System.out.println("Error enviando mensaje SHIELD: " + e.getMessage());
        }
    }
}

