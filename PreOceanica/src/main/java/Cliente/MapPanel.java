/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cliente;

import LogicaJuego.Casilla;
import LogicaJuego.Luchador;
import LogicaJuego.Mapa;
import java.awt.*;
import java.util.*;
import javax.swing.JPanel;
import LogicaJuego.EstadoCasilla;
/**
 *
 * @author Reyne
 */
public class MapPanel extends JPanel {
    private Mapa mapa;
    private final Map<String, Color> colorPorLuchador = new HashMap<>();
    private final int cell = 20; // tamaño casilla

    public void setData(Mapa mapa, java.util.List<Luchador> luchadores) {
        this.mapa = mapa;
        colorPorLuchador.clear();
        if (luchadores != null) {
            Color[] paleta = { new Color(0x1f77b4), new Color(0xff7f0e), new Color(0x2ca02c) };
            for (int i = 0; i < luchadores.size(); i++) {
                colorPorLuchador.put(luchadores.get(i).getNombre(), paleta[i % paleta.length]);
            }
        }
        if (mapa != null) {
            setPreferredSize(new Dimension(mapa.getColumnas()*cell, mapa.getFilas()*cell));
        }
        revalidate();
        repaint();
    }

    @Override protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (mapa == null) return;

        for (int r = 0; r < mapa.getFilas(); r++) {
            for (int c = 0; c < mapa.getColumnas(); c++) {
Casilla cas = mapa.getCasilla(r, c);
Color fill = new Color(60,60,60);

if (cas.getPropietario() != null) {
    Color base = colorPorLuchador.getOrDefault(cas.getPropietario().getNombre(), Color.GRAY);

    // aclarar/oscurecer según vida
    double v = cas.getVida(); // 0–100
    double k = 0.5 + 0.5*(v / 100.0);
    fill = new Color(
        (int)(base.getRed()   * k),
        (int)(base.getGreen() * k),
        (int)(base.getBlue()  * k)
    );

    if (cas.getEstado() == EstadoCasilla.DESTRUIDA) {
        fill = Color.BLACK;
    }
}

int x = c * cell;
int y = r * cell;

g.setColor(fill);
g.fillRect(x, y, cell, cell);

// borde general
g.setColor(new Color(30,30,30));
g.drawRect(x, y, cell, cell);

// overlay para volcán / remolino / radioactivo
if (cas.isVolcan()) {
    g.drawString("V", x + 3, y + 12);
}
if (cas.isRemolino()) {
    g.drawString("R", x + cell - 8, y + 12);
}
if (cas.isRadioactiva()) {
    g.drawString("X", x + cell/2 - 3, y + cell - 4);
}

            }
        }
    }


}

