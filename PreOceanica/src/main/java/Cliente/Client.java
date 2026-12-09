 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cliente;

import LogicaJuego.Luchador;
import LogicaJuego.Mapa;
import Models.CommandFactory;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author diego
 */
public class Client {
    private final int PORT = 35500;
    private final String IP_ADDRESS = "localhost";
    private Socket socket;
    private FrameClient refFrame;
    public ObjectInputStream objectListener;
    public ObjectOutputStream objectSender;
    private ThreadClient threadClient;
    // estado de juego del compadre jugador:
    private List<Luchador> luchadores;
    private List<Luchador> luchadoresAgregadosPantalla = new ArrayList<>();
    private Mapa mapa; // mapa propio del jugador
    // Buff FORCE
    private boolean fuerzaPendiente = false;
    private double fuerzaPorcentaje = 0;
    private String luchadorFuerza = null;

    
    private boolean ready = false;
    
    public String name;

    
    public Client(FrameClient refFrame, String name) {
        this.refFrame = refFrame;
        this.name = name;
        this.connect();
        luchadores = new ArrayList<>();
    }
    
    private void connect (){
        try {
            socket = new Socket(IP_ADDRESS , PORT);
            objectSender =  new ObjectOutputStream (socket.getOutputStream());
            objectSender.flush();
            objectListener =  new ObjectInputStream (socket.getInputStream());
            
            threadClient =  new ThreadClient(this);
            threadClient.start();
            
            
            //envía el nombre
            String args[] = {"NAME", this.name};
            objectSender.writeObject(CommandFactory.getCommand(args));
            
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

    
    public Luchador buscarLuchadorPorNombre(String nombre) {
        for (Luchador l : luchadores) {
            if (l.getNombre().equalsIgnoreCase(nombre)) {
                return l;
            }
        }
    return null;
    }
    
    public Luchador buscarLuchadorSeleccionado(String nombre) {
        for (Luchador l : luchadoresAgregadosPantalla) {
            if (l.getNombre().equalsIgnoreCase(nombre)) {
                return l;
            }
        }
    return null;
    }

    public Mapa getMapa() {
        return mapa;
    }

    public boolean isReady() {
        return ready;
    }
    
    public List<Luchador> getLuchadores() {
        return luchadores;
    }

    public ObjectInputStream getObjectListener() {
        return objectListener; 
    }

    public ObjectOutputStream getObjectSender() {
        return objectSender;
    }   

    public FrameClient getRefFrame() {
        return refFrame;
    }

    public String getName() {
        return name;
    }
    
    public List<Luchador> getLuchadoresAgregadosPantalla() {
        return luchadoresAgregadosPantalla;
    }
    
    public void setMapa(Mapa mapa) {
        this.mapa = mapa;
    }

    public void setReady(boolean ready) {
        this.ready = ready;
    }
 
    public boolean isFuerzaPendiente() {
        return fuerzaPendiente;
    }

    public double getFuerzaPorcentaje() {
        return fuerzaPorcentaje;
    }

    public String getLuchadorFuerza() {
        return luchadorFuerza;
    }

    public void activarFuerza(String nombreLuchador, int porcentaje) {
        this.fuerzaPendiente = true;
        this.fuerzaPorcentaje = porcentaje;
        this.luchadorFuerza = nombreLuchador;
    }

    public void consumirFuerza() {
        this.fuerzaPendiente = false;
        this.fuerzaPorcentaje = 0;
        this.luchadorFuerza = null;
    }


    }
