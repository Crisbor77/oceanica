/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servidor;

import Models.Command;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author diego
 */
public class Server {
    private final int PORT = 35500;
    private final int maxConections = 4;
    private ServerSocket serverSocket;
    private ArrayList<ThreadServidor> connectedClients; // arreglo de hilos por cada cliente conectado
    private ArrayList<String> readys; // arreglo de clientes listos para el juego
    //referencia a la pantalla
    FrameServer refFrame;
    private ThreadConnections connectionsThread;
    private ArrayList<ThreadServidor> ordenTurnos = new ArrayList<>();
    private int indiceTurnoActual = 0;
    private boolean juegoPorTurnosIniciado = false;


    public Server(FrameServer refFrame) {
        connectedClients = new ArrayList<ThreadServidor>();
        readys = new ArrayList<>();
        this.refFrame = refFrame;
        this.init();
        connectionsThread = new ThreadConnections(this);
        connectionsThread.start();
    }
    
    public void inicializarTurnos() {
        ordenTurnos.clear();
        ordenTurnos.addAll(connectedClients); // lista de jugadores conectados
        Collections.shuffle(ordenTurnos); // aleatorio solo UNA VEZ
        indiceTurnoActual = 0;

        // Notificar el orden final al iniciar el juego
        refFrame.writeMessage("Orden de turnos:");
            for (ThreadServidor t : ordenTurnos) {
                refFrame.writeMessage(" - " + t.getName());
            }
        }
    
    public ThreadServidor getJugadorActual() {
        return ordenTurnos.get(indiceTurnoActual);
    }
    
    public void siguienteTurno() {
        if (ordenTurnos.isEmpty()) return;

        int intentos = 0;
        do {
            indiceTurnoActual = (indiceTurnoActual + 1) % ordenTurnos.size();
            intentos++;
        } while (ordenTurnos.get(indiceTurnoActual).isLoser
                 && intentos <= ordenTurnos.size());
    }

    //método que inicializa el server
    private void init(){
        try {
            serverSocket = new ServerSocket(PORT);
            refFrame.writeMessage("Server running!!!");
        } catch (IOException ex) {
            refFrame.writeMessage("Error: " + ex.getMessage());
        }
    }
    
    void executeCommand(Command comando) {
        if (comando.isIsBroadcast())
            this.broadcast(comando);
        else
            this.sendPrivate(comando);

    }
    
    public void broadcast(Command comando){
        for (ThreadServidor client : connectedClients) {
            try {
                client.objectSender.writeObject(comando);
            } catch (IOException ex) {
                
            }
        }

    }
    
    public void sendPrivate(Command comando){
        //asumo que el nombre del cliente viene en la posición 1 .  private_message Andres "Hola"
        if (comando.getParameters().length <= 1)
            return;
        
        String searchName =  comando.getParameters()[1];
        
        for (ThreadServidor client : connectedClients) {
            if (client.name.equals(searchName)){
                try {
                //simulo enviar solo al primero, pero debe buscarse por nombre
                    client.objectSender.writeObject(comando);
                    break;
                } catch (IOException ex) {
                
                }
            }
        }
    }
    
    
    public void showAllNames(){
        this.refFrame.writeMessage("Usuarios conectados");
        for (ThreadServidor client : connectedClients) {
            this.refFrame.writeMessage(client.name);
        }
    }
    
    public ThreadServidor buscarThreadPorNombre(String nombre) {
    for (ThreadServidor t : connectedClients) {
        if (t.name != null && t.name.equals(nombre)) {
            return t;
        }
    }
    return null;
}

    public int getMaxConections() {
        return maxConections;
    }

    public ServerSocket getServerSocket() {
        return serverSocket;
    }

    public ArrayList<ThreadServidor> getConnectedClients() {
        return connectedClients;
    }

    public FrameServer getRefFrame() {
        return refFrame;
    }

    public ArrayList<String> getReadys() {
        return readys;
    }
    
    
    public boolean hayOrdenTurnos() {
        return !ordenTurnos.isEmpty();   // true cuando ya se llamó a inicializarTurnos()
}
//Varas relacionadas con el fin del juego
    private boolean juegoTerminado = false;

public boolean isJuegoTerminado() {
    return juegoTerminado;
}

public void setJuegoTerminado(boolean juegoTerminado) {
    this.juegoTerminado = juegoTerminado;
}
public boolean isJuegoPorTurnosIniciado() {
    return juegoPorTurnosIniciado;
}

public void setJuegoPorTurnosIniciado(boolean juegoPorTurnosIniciado) {
    this.juegoPorTurnosIniciado = juegoPorTurnosIniciado;
}

}
