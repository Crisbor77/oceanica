/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaJuego;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author crisb
 */
public class Casilla {
    private double vida;                 // Porcentaje de vida (0–100)
    private boolean ocupada;             // Si pertenece a un luchador
    private Luchador propietario;        // Referencia al luchador dueño
    private boolean volcan;              // Marcador de volcán
    private boolean remolino;            // Marcador de remolino
    private boolean radioactiva;         // Si tiene basura radioactiva
    private List<String> historial;      // Lista de eventos ocurridos en esta casilla
    private int radioRemolino;            // radio del remolino si esta casilla es centro
    private int toneladasBasura;          // total de toneladas de basura en la casilla
    private int toneladasRadioactivas;    // cuántas de esas son radioactivas


    // Constructor
    public Casilla() {
        this.vida = 100.0;
        this.ocupada = false;
        this.volcan = false;
        this.remolino = false;
        this.radioactiva = false;
        this.historial = new ArrayList<>();
        this.radioRemolino = 0;
        this.toneladasBasura = 0;
        this.toneladasRadioactivas = 0;
        this.factorDefensaTemporal = 1.0;
        this.ataquesProtegidosRestantes = 0;
    }

    // ================= Métodos principales =================

    public void asignarPropietario(Luchador luchador) {
        this.propietario = luchador;
        this.ocupada = (luchador != null);
    }

    public void recibirDanio(double porcentaje) {
        if (vida <= 0) return;

        double danoAplicado = porcentaje;

        if (ataquesProtegidosRestantes > 0) {
            double antes = porcentaje;
            danoAplicado = porcentaje * factorDefensaTemporal;
            ataquesProtegidosRestantes--;
            historial.add("Escudo activo: daño reducido de "
                    + String.format("%.1f", antes) + "% a "
                    + String.format("%.1f", danoAplicado) + "%");
            if (ataquesProtegidosRestantes <= 0) {
                factorDefensaTemporal = 1.0;
            }
        }

        vida -= danoAplicado;
        if (vida < 0) vida = 0;
        historial.add("Recibió daño de " + String.format("%.1f", danoAplicado) + "%");
    }


    public void sanar(double porcentaje) {
        vida += porcentaje;
        if (vida > 100) vida = 100;
        historial.add("Sanó " + porcentaje + "%");
    }

    public void agregarEvento(String evento) {
        historial.add(evento);
    }
    public EstadoCasilla getEstado() {
        if (vida <= 0) return EstadoCasilla.DESTRUIDA;
        if (vida < 100) return EstadoCasilla.DANADA;
        return EstadoCasilla.INTACTA;
    }

public void activarEscudo(double factor, int ataques) {
    this.factorDefensaTemporal = factor;
    this.ataquesProtegidosRestantes = ataques;
    historial.add("Escudo activado: próximos " + ataques
            + " ataque(s) con factor " + String.format("%.2f", factor));
}


    @Override
    public String toString() {
        return switch (getEstado()) {
            case DESTRUIDA -> "X";
            case DANADA    -> "-";
            case INTACTA   -> "O";
        };
    }

    
        public String getResumenEstado() {
        StringBuilder sb = new StringBuilder();

        sb.append("Vida: ").append(String.format("%.1f", vida)).append("% | ");

        switch (getEstado()) {
            case INTACTA -> sb.append("Estado: INTACTA");
            case DANADA -> sb.append("Estado: DAÑADA");
            case DESTRUIDA -> sb.append("Estado: DESTRUIDA");
        }

        if (propietario != null) {
            sb.append(" | Dueño: ").append(propietario.getNombre());
        } else {
            sb.append(" | Dueño: ninguno");
        }

        if (volcan) sb.append(" | VOLCÁN");
        if (remolino) sb.append(" | REMOLINO");
        if (radioactiva) sb.append(" | BASURA RADIOACTIVA");

        return sb.toString();
    }
    // ================= Getters =================
    public double getVida() { return vida; }
    public boolean estaDestruida() { return vida <= 0; }
    public boolean isOcupada() { return ocupada; }
    public Luchador getPropietario() { return propietario; }
    public boolean isVolcan() { return volcan; }
    public boolean isRemolino() { return remolino; }
    public boolean isRadioactiva() { return radioactiva; }
    public List<String> getHistorial() { return historial; }

    // ================= Setters =================
    public void setVolcan(boolean volcan) { this.volcan = volcan; }
    public void setRemolino(boolean remolino) { this.remolino = remolino; }
    public void setRadioactiva(boolean radioactiva) { this.radioactiva = radioactiva; }
    
    // ======= Remolino =======
public int getRadioRemolino() {
    return radioRemolino;
}

public void setRadioRemolino(int radioRemolino) {
    this.radioRemolino = radioRemolino;
}

// ======= Basura / Radiactividad =======
public int getToneladasBasura() {
    return toneladasBasura;
}

public int getToneladasRadioactivas() {
    return toneladasRadioactivas;
}

/**
 * Agrega 1 tonelada de basura. Si es radioactiva, marca la casilla como radioactiva.
 */
public void agregarBasura(boolean esRadioactiva) {
    toneladasBasura++;
    if (esRadioactiva) {
        toneladasRadioactivas++;
        this.radioactiva = true;
        historial.add("Llegó 1 tonelada de basura radioactiva.");
    } else {
        historial.add("Llegó 1 tonelada de basura no radioactiva.");
    }
}
private double factorDefensaTemporal;  // 1.0 = sin escudo
private int ataquesProtegidosRestantes; // cuántos ataques reduce

}
