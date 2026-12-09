/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;
import Cliente.Client;
import LogicaJuego.Mapa;
import Servidor.Server;
import Servidor.ThreadServidor;
/**
 *
 * @author Reyne
 */
public class CommandAllReady extends Command {

    public CommandAllReady(String[] args) { // ALL_READY
        super(CommandType.ALL_READY, args);
    }

    @Override
    public void processForServer(ThreadServidor threadServidor) {
        // El server solo retransmite ALL_READY a todos
        this.setIsBroadcast(true);
        
        Server server = threadServidor.getServer();
        
        server.inicializarTurnos();
        server.setJuegoPorTurnosIniciado(true);


        for (ThreadServidor ts : server.getConnectedClients()){
            enviarMensaje(ts, "🔀 Orden de turnos aleatorio generado. Turno inicial: " 
                + server.getJugadorActual().getName());
        }
        //TODO, verificar isReady en cada thread de connected clients
        //Si es true en todos, se crea el mapa.
    }

    @Override
    public void processInClient(Client client) {
        
        // Crear y asignar mapa local
        
        client.getRefFrame().writeBitacora("Todos los jugadores estan READY.\nInicia el juego.");
        Mapa mapa = new Mapa();
        mapa.asignarCasillasALuchadores(client.getLuchadoresAgregadosPantalla());
        client.setMapa(mapa);
        int asignadas = client.getRefFrame().contarCasillasAsignadas(mapa);
        client.getRefFrame().writeMessage("Casillas asignadas: " + asignadas);
        
        client.getRefFrame().writeMessage(mapa.getCasilla(0, 0).getPropietario().getNombre());
        client.getRefFrame().writeMessage(mapa.getCasilla(0, 29).getPropietario().getNombre());
        client.getRefFrame().writeMessage(mapa.getCasilla(19, 0).getPropietario().getNombre());
        client.getRefFrame().writeMessage(mapa.getCasilla(19, 29).getPropietario().getNombre());


        // Feedback al jugador
        client.getRefFrame().writeMessage(" ¡Todos READY! Tu mapa fue creado y casillas asignadas por porcentaje.");
        client.getRefFrame().writeMessage("Mostrando mapa en consola (temporal)...");
        // Imprime en consola de NetBeans (temporal, Fase 1)
        mapa.mostrarMapa();
        client.getRefFrame().renderMapaEnPantalla(mapa, client.getLuchadoresAgregadosPantalla());
        client.getRefFrame().writeEstado(101, client.getLuchadoresAgregadosPantalla().get(0).getPorcentaje(),
                   client.getLuchadoresAgregadosPantalla().get(1).getPorcentaje(), 
                   client.getLuchadoresAgregadosPantalla().get(2).getPorcentaje());

    }
    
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
