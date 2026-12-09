/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Cliente.Client;
import Servidor.ThreadServidor;
import Models.CommandType;

public class CommandReady extends Command {

    public CommandReady(String[] args) { // READY
        super(CommandType.READY, args);
    }

    @Override
    public void processForServer(ThreadServidor threadServidor) {
        this.setIsBroadcast(true);

        // Si no estaba ready, lo marca
        if (!threadServidor.isReady) {
            threadServidor.isReady = true;
            threadServidor.getServer().getReadys().add(threadServidor.name);
            threadServidor.getServer().getRefFrame().writeMessage("Jugador " + threadServidor.name + " READY.");
        }

        // Mostrar mensaje siempre
        threadServidor.getServer().getRefFrame().writeMessage("Ya estás READY.");

        // -------- VERIFICAR SI TODOS ESTÁN LISTOS --------
        boolean todosListos = true;

        for (ThreadServidor ts : threadServidor.getServer().getConnectedClients()) {
            if (!ts.isReady) {
                todosListos = false;
                break;
            }
        }

        // -------- SI TODOS ESTÁN READY → MANDAR ALL_READY --------
        if (todosListos && !threadServidor.getServer().getConnectedClients().isEmpty()) {

            CommandAllReady cmd = new CommandAllReady(new String[]{});
            cmd.setIsBroadcast(true);

            threadServidor.getServer().broadcast(cmd);
            threadServidor.getServer().getRefFrame().writeMessage("⚡ TODOS LOS JUGADORES LISTOS → Enviando ALL_READY.");
        }
    }

    @Override
    public void processInClient(Client client) {
        // Ready no hace nada en el cliente
        client.getRefFrame().writeBitacora("El jugador " + client.getName() + " ahora esta READY.");
    }
}
