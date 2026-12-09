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

public class CommandHeal extends Command {

    public CommandHeal(String[] args) {
        super(CommandType.HEAL, args);
    }

    @Override
    public void processForServer(ThreadServidor threadServidor) {
        this.setIsBroadcast(false);
        Server server = threadServidor.getServer();

        if (server.isJuegoTerminado()) {
            enviarMensaje(threadServidor,
                    "⛔ La partida ya ha terminado. No puedes usar HEAL.");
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

        // Enviar de vuelta solo al mismo jugador
        try {
            threadServidor.objectSender.writeObject(this);
            threadServidor.objectSender.flush();
        } catch (Exception e) {
            System.out.println("Error enviando HEAL: " + e.getMessage());
        }

        // Pasar turno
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
                    "HEAL: luchador " + nombreLuchador + " no está seleccionado.");
            return;
        }

        Mapa mapa = client.getMapa();
        if (mapa == null) {
            client.getRefFrame().writeMessage("HEAL: aún no tienes mapa asignado.");
            return;
        }

        int sanidad = luchador.getSanidad(); // 50, 75 o 100
        int filas = mapa.getFilas();
        int cols  = mapa.getColumnas();
        int casillasSanadas = 0;

        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < cols; c++) {
                Casilla cas = mapa.getCasilla(f, c);
                if (cas == null) continue;

                if (luchador.equals(cas.getPropietario())
                        && cas.getEstado() == EstadoCasilla.DANADA) {
                    cas.sanar(sanidad);
                    casillasSanadas++;
                }
            }
        }

        client.getRefFrame().writeMessage(
                "💚 " + luchador.getNombre() + " usa HEAL y sana "
                        + casillasSanadas + " casillas dañadas (" + sanidad + "%).");
        client.getRefFrame().writeBitacora(
                "💚 " + luchador.getNombre() + " usa HEAL y sana "
                        + casillasSanadas + " casillas dañadas.");

        mapa.mostrarMapa();
        client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
    }

    private void enviarMensaje(ThreadServidor ts, String texto) {
        try {
            CommandMessage msg = new CommandMessage(new String[]{"MESSAGE", texto});
            ts.objectSender.writeObject(msg);
            ts.objectSender.flush();
        } catch (Exception e) {
            System.out.println("Error enviando mensaje HEAL: " + e.getMessage());
        }
    }
}
