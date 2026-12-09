/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import Cliente.Client;
import Servidor.ThreadServidor;
import javax.swing.JOptionPane;


public class CommandGameOver extends Command {

    public CommandGameOver(String[] args) {
        super(CommandType.GAME_OVER, args);
    }

    @Override
    public void processForServer(ThreadServidor threadServidor) {
        // El server simplemente lo retransmite a todos
        this.setIsBroadcast(true);
    }

    @Override
    public void processInClient(Client client) {
        String ganador = (getParameters().length > 1) ? getParameters()[1] : "?";

        String msg;
        if (client.getName().equalsIgnoreCase(ganador)) {
            msg = "🏆 ¡Has ganado la partida!";
        } else {
            msg = "🏆 El jugador " + ganador + " ha ganado la partida.";
        }

        // Mostrar en ambas áreas
        client.getRefFrame().writeMessage(msg);
        client.getRefFrame().writeAttack(msg);

        // Popup bonito
        JOptionPane.showMessageDialog(
            client.getRefFrame(),
            msg,
            "Fin de la partida",
            JOptionPane.INFORMATION_MESSAGE
        );

        // Bloquear comandos
        client.getRefFrame().bloquearComandos();
    }
}
