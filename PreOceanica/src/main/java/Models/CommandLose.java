/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Reyne
 */
package Models;

import Cliente.Client;
import Servidor.ThreadServidor;
import Servidor.Server;


public class CommandLose extends Command {

    public CommandLose(String[] args) {
        super(CommandType.LOSE, args);
    }

    @Override
    public void processForServer(ThreadServidor threadServidor) {
        this.setIsBroadcast(true);

        Server server = threadServidor.getServer();

        String nombrePerdedor = (getParameters().length > 1)
                ? getParameters()[1]
                : threadServidor.name;

        // Si ya estaba perdido, no repetir
        if (threadServidor.isLoser) return;

        threadServidor.isLoser = true;
        server.getRefFrame().writeMessage("💀 Jugador " + nombrePerdedor + " ha perdido.");

        // Contar cuántos siguen vivos
        int vivos = 0;
        ThreadServidor posibleGanador = null;

        for (ThreadServidor ts : server.getConnectedClients()) {
            if (!ts.isLoser) {
                vivos++;
                posibleGanador = ts;
            }
        }

        // Si queda solo uno vivo y aún no se había terminado la partida
        if (vivos == 1 && posibleGanador != null && !server.isJuegoTerminado()) {
            server.setJuegoTerminado(true);

            String nombreGanador = posibleGanador.name;
            String msg = "🏆 El jugador " + nombreGanador + " ha ganado la partida.";
            server.getRefFrame().writeMessage(msg);

            // Enviar GAME_OVER a todos
            CommandGameOver go = new CommandGameOver(
                new String[]{"GAME_OVER", nombreGanador}
            );
            go.setIsBroadcast(true);
            server.broadcast(go);
        }
    }

    @Override
    public void processInClient(Client client) {
        String perdedor = (getParameters().length > 1) ? getParameters()[1] : "?";

        if (client.getName().equalsIgnoreCase(perdedor)) {
            client.getRefFrame().writeMessage(
                "💀 Has perdido. Todos tus luchadores fueron derrotados."
            );
        } else {
            client.getRefFrame().writeMessage(
                "💀 El jugador " + perdedor + " ha perdido."
            );
        }
    }
}

