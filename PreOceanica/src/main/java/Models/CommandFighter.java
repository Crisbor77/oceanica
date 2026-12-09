package Models;

import Cliente.Client;
import LogicaJuego.Luchador;
import Servidor.ThreadServidor;
import java.util.Arrays;

public class CommandFighter extends Command {

    public CommandFighter(String[] args) { // FIGHTER ...
        super(CommandType.FIGHTER, args);
    }

    @Override
    public void processForServer(ThreadServidor threadServidor) {
        // Se retransmite a todos (cada cliente filtrará por dueño)
        this.setIsBroadcast(true);
    }

    @Override
    public void processInClient(Client client) {
        // Mostrar args en consola para debug
        System.out.println("[DEBUG] Ejecutando CommandFighter con args: " + Arrays.toString(getParameters()));

        // Validación: al menos 9 parámetros
        if (getParameters() == null || getParameters().length < 9) {
            client.getRefFrame().writeMessage(
                "Error: parámetros insuficientes para FIGHTER.\n" +
                "Uso correcto:\n" +
                "FIGHTER <NOMBRE> <IMAGEN(1-11)> <PORCENTAJE_MAPA> <GRUPO> <PODER> <RESISTENCIA> <SANIDAD> <DUEÑO>\n" +
                "Ejemplo:\nFIGHTER Bob 3 40 RELEASE_THE_KRAKEN 100 75 50 Cristian"
            );
            return;
        }

        String nombre = getParameters()[1];
        int imagen, poder, resistencia, sanidad;
        int porcentaje;
        String grupo = getParameters()[4];
        String dueno = getParameters()[8]; // dueño del luchador

        // Parsear números con try/catch para evitar crash
        try {
            imagen = Integer.parseInt(getParameters()[2]);
            porcentaje = Integer.parseInt(getParameters()[3]);
            poder = Integer.parseInt(getParameters()[5]);
            resistencia = Integer.parseInt(getParameters()[6]);
            sanidad = Integer.parseInt(getParameters()[7]);
        } catch (NumberFormatException e) {
            client.getRefFrame().writeMessage("Error: formato numérico inválido en los parámetros.");
            System.out.println("[ERROR] NumberFormatException: " + e.getMessage());
            return;
        }

        // ----------------- VALIDACIONES ------------------------------

        
            
            
        
        // Evita luchadores del mismo nombre
        for (Luchador L : client.getLuchadores()) {
            if (L.getNombre().equalsIgnoreCase(nombre)) {
                client.getRefFrame().writeMessage("Error: el nombre del luchador ya existe.");
                return;
            }
        }

        // Valida que el luchador sea del cliente actual
        System.out.println("[DEBUG] Dueño=" + dueno + " | client.name=" + client.name);
        if (!dueno.equalsIgnoreCase(client.name)) {
            client.getRefFrame().writeMessage("Error: no puedes crear un luchador que no te pertenece.");
            return;
        }

        // Valida que los porcentajes sean de 50, 75, 100
        if ((poder != 50 && poder != 75 && poder != 100) ||
            (resistencia != 50 && resistencia != 75 && resistencia != 100) ||
            (sanidad != 50 && sanidad != 75 && sanidad != 100)) {

            client.getRefFrame().writeMessage("Error: los valores de poder, resistencia y sanidad deben ser 50, 75 o 100.");
            return;
        }
        
        // Valida que el porcentaje del mapa no sea mayor a 100
        if (porcentaje > 50){
            client.getRefFrame().writeMessage("El porcentaje de mapa debe ser 50 o menor.");
            return;
        }

        // ----------------- CREACIÓN DE LUCHADOR ------------------------------

        String url;
        switch (imagen) {
            case 1:  url = "/img/kraken.jpg"; break;
            case 2:  url = "/img/mujer.jpg"; break;
            case 3:  url = "/img/tiburon.jpg"; break;
            case 4:  url = "/img/anguila.jpg"; break;
            case 5:  url = "/img/sirena.jpg"; break;
            case 6:  url = "/img/pirata.jpg"; break;
            case 7:  url = "/img/princesacoral.jpg"; break;
            case 8:  url = "/img/rey.jpg"; break;
            case 9:  url = "/img/humana.jpg"; break;
            case 10: url = "/img/calamar.jpg"; break;
            case 11: url = "/img/alga.jpg"; break;
            default:
                client.getRefFrame().writeMessage(
                    "Error: imagen inválida. Debe ser un número entre 1 y 11."
                );
                return;
        }

        Luchador nuevo = null;
        String grupoUpper = grupo.toUpperCase();

        switch (grupoUpper) {
            case "FISH_TELEPATHY":
                nuevo = new LogicaJuego.FISH_TELEPATHY(nombre, url, porcentaje, poder, resistencia, sanidad);
                break;
            case "POSEIDON_TRIDENT":
                nuevo = new LogicaJuego.POSEIDON_TRIDENT(nombre, url, porcentaje, poder, resistencia, sanidad);
                break;
            case "RELEASE_THE_KRAKEN":
                nuevo = new LogicaJuego.RELEASE_THE_KRAKEN(nombre, url, porcentaje, poder, resistencia, sanidad);
                break;
            case "THUNDERS_UNDER_THE_SEA":
                nuevo = new LogicaJuego.THUNDERS_UNDER_THE_SEA(nombre, url, porcentaje, poder, resistencia, sanidad);
                break;
            case "UNDERSEA_FIRE":
                nuevo = new LogicaJuego.UNDERSEA_FIRE(nombre, url, porcentaje, poder, resistencia, sanidad);
                break;
            case "WAVES_CONTROL":
                nuevo = new LogicaJuego.WAVES_CONTROL(nombre, url, porcentaje, poder, resistencia, sanidad);
                break;
            default:
                client.getRefFrame().writeMessage("Error: grupo no válido.");
                return;
        }

        // Agregar al cliente
        client.getLuchadores().add(nuevo);

        // ----------------- MENSAJES ------------------------------
        client.getRefFrame().writeMessage(
            "Luchador Creado: [" + nombre + " - " + grupoUpper + " - " + porcentaje + "% - " +
            "P:" + poder + " R:" + resistencia + " S:" + sanidad + "]"
        );
        client.getRefFrame().writeMessage("[DBG] Dueño=" + dueno + " | Cliente=" + client.name);
        client.getRefFrame().writeMessage("[DBG] Total luchadores: " + client.getLuchadores().size());
        System.out.println("[DEBUG] Luchador agregado correctamente a client.getLuchadores()");
        client.getRefFrame().writeBitacora("Creaste un Luchador tipo: "+nuevo.getGrupo());
    }
}
