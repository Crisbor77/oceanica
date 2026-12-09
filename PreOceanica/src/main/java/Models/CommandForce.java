/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Cliente.Client;
import LogicaJuego.Luchador;
import Servidor.Server;
import Servidor.ThreadServidor;

public class CommandForce extends Command {

    public CommandForce(String[] args) {
        super(CommandType.FORCE, args);
    }

    @Override
    public void processForServer(ThreadServidor threadServidor) {
        this.setIsBroadcast(false);
        Server server = threadServidor.getServer();

        if (server.isJuegoTerminado()) {
            enviarMensaje(threadServidor,
                    "⛔ La partida ya ha terminado. No puedes usar FORCE.");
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
            System.out.println("Error enviando FORCE: " + e.getMessage());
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
                    "FORCE: luchador " + nombreLuchador + " no está seleccionado.");
            return;
        }

        int poder = luchador.getPoder(); // 50, 75 o 100
        client.activarFuerza(luchador.getNombre(), poder);

        client.getRefFrame().writeMessage(
                "💥 " + luchador.getNombre()
                        + " concentra su fuerza. Su próximo ataque con este luchador hará +"
                        + poder + "% de daño.");
        client.getRefFrame().writeBitacora("💥 " + luchador.getNombre()
                        + " concentra su fuerza.");
    }

    private void enviarMensaje(ThreadServidor ts, String texto) {
        try {
            CommandMessage msg = new CommandMessage(new String[]{"MESSAGE", texto});
            ts.objectSender.writeObject(msg);
            ts.objectSender.flush();
        } catch (Exception e) {
            System.out.println("Error enviando mensaje FORCE: " + e.getMessage());
        }
    }
}

