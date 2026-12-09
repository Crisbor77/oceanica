/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LogicaJuego;

/**
 *
 * @author crisb
 */
public abstract class Luchador {
    protected String nombre;
    protected String imagen;
    protected int porcentajeCivilizacion;
    protected int poder;         // 50, 75 o 100
    protected int resistencia;   // 50, 75 o 100
    protected int sanidad;       // 50, 75 o 100
    protected GrupoAtaque grupo;
    protected boolean vivo;

    public Luchador(String nombre, String imagen, int porcentajeCivilizacion,
                    int poder, int resistencia, int sanidad, GrupoAtaque grupo) {
        this.nombre = nombre;
        this.imagen = imagen;
        this.porcentajeCivilizacion = porcentajeCivilizacion;
        this.poder = poder;
        this.resistencia = resistencia;
        this.sanidad = sanidad;
        this.grupo = grupo;
        this.vivo = true;
    }

    // Métodos base comunes
    public void atacar(Luchador enemigo) {}
    public void sanarCasillas(Mapa mapa, int porcentaje) {}
    public void defender() {}
    public void potenciarAtaque() {}

    public boolean estaVivo() { return vivo; }
    public String getNombre() { return nombre; }
    public GrupoAtaque getGrupo() { return grupo; }
    public String getImagen() { return imagen; }
    public int getPoder() { return poder; }
    public int getResistencia() { return resistencia; }
    public int getSanidad() { return sanidad;}
    public int getPorcentaje() { return porcentajeCivilizacion;}
    

    @Override
    public String toString() {
        return String.format("%s [%s] P:%d R:%d S:%d %%civ:%.0f%%",
                nombre, grupo, poder, resistencia, sanidad, porcentajeCivilizacion);
    }
}
