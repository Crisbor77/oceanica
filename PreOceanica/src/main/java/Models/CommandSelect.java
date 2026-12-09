package Models;

import Cliente.Client;
import LogicaJuego.Luchador;
import Servidor.ThreadServidor;

public class CommandSelect extends Command {

    public CommandSelect(String[] args) { // SELECT <nombreLuchador>
        super(CommandType.SELECT, args);
    }

    @Override
    public void processForServer(ThreadServidor threadServidor) {
        this.setIsBroadcast(true);
    }

    @Override
    public void processInClient(Client client) {
        // Validación de argumentos
        if (getParameters() == null || getParameters().length < 2) {
            client.getRefFrame().writeMessage("Uso: SELECT <nombreLuchador>");
            return;
        }
        
        int porcentajeTotal = 0;
        String nombre = getParameters()[1];

        // Buscar el luchador en la lista del jugador
        Luchador seleccionado = null;
        for (Luchador l : client.getLuchadores()) {
            if (l.getNombre().equalsIgnoreCase(nombre)) {
                seleccionado = l;
                break;
            }
        }

        if (seleccionado == null) {
            client.getRefFrame().writeMessage("Luchador no encontrado.\n");
            return;
        }
        
        // Validación: no se puede agregar si ya existe un luchador en pantalla
        // con el mismo valor de sanidad, poder o resistencia
        for (Luchador agregado : client.getLuchadoresAgregadosPantalla()) {
            if (agregado.getSanidad() == seleccionado.getSanidad()) {
                client.getRefFrame().writeMessage(
                    "Error: ya hay un luchador con " + seleccionado.getSanidad() + "% de sanidad."
                );
                return;
            }
            if (agregado.getPoder() == seleccionado.getPoder()) {
                client.getRefFrame().writeMessage(
                    "Error: ya hay un luchador con " + seleccionado.getPoder() + "% de poder."
                );
                return;
            }
            if (agregado.getResistencia() == seleccionado.getResistencia()) {
                client.getRefFrame().writeMessage(
                    "Error: ya hay un luchador con " + seleccionado.getResistencia() + "% de resistencia."
                );
                return;
            }
        }
        
        //Calcula el porcentaje de mapa actual
        for (Luchador agregado : client.getLuchadoresAgregadosPantalla()) {
            porcentajeTotal += agregado.getPorcentaje();
        }
        
        int porcentaje = seleccionado.getPorcentaje();
        
        // Valida el porcentaje del nuevo luchador seleccionado.
        if (client.getLuchadoresAgregadosPantalla().size() == 1){
            if (porcentajeTotal + porcentaje >= 100){
                client.getRefFrame().writeMessage("Los luchadores seleccionados superan el 100% del mapa.\nEscoja un luchador con " +
                        (100-porcentajeTotal)/2 + "% de mapa o aproximado.\nPuede crearlo de ser necesario.");
                return;
            }
        }
        if (client.getLuchadoresAgregadosPantalla().size() == 2){
            if (porcentajeTotal + porcentaje > 100){
                client.getRefFrame().writeMessage("Los luchadores seleccionados superan el 100% del mapa.\nEscoja un luchador con " +
                        (100-porcentajeTotal) + "% de mapa.\nPuede crearlo de ser necesario.");
                return;
            }
            if (porcentajeTotal + porcentaje < 100){
                client.getRefFrame().writeMessage("Los luchadores seleccionados no ocupan el 100% del mapa.\nEscoja un luchador con " +
                        (100-porcentajeTotal) + "% de mapa.\nPuede crearlo de ser necesario.");
                return;
            }
        }

        // Si pasa las validaciones, se agrega al frame
        System.out.println("[DEBUG] Agregando luchador: " + seleccionado.getNombre());
        client.getRefFrame().writeLuchador(seleccionado);
        client.getRefFrame().writeMessage("Luchador " + seleccionado.getNombre() + " agregado correctamente a la pantalla.\n");
        
        client.getRefFrame().writeBitacora("Seleccionaste el luchador: " + seleccionado.getNombre());
    }
}
