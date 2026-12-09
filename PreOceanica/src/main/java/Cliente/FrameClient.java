/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Cliente;

import LogicaJuego.Luchador;
import LogicaJuego.GrupoAtaque;
import Models.Command;
import Models.CommandAttack;
import Models.CommandFactory;
import Models.CommandMessage;
import Models.CommandUtil;
import java.io.IOException;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import LogicaJuego.Casilla;


/**
 *
 * @author diego
 */
public class FrameClient extends javax.swing.JFrame {

    
    
    private Client client;
    /**
     * Creates new form FrameClient
     */
    public FrameClient() {
        initComponents();
        String name = JOptionPane.showInputDialog(this, "Ingrese su nombre");
        this.setTitle(name);
        client =  new Client(this, name);
        
        
    }
    
    public void writeMessage(String msg){
        txaMessages.append(msg + "\n");
    }
    
    public void writeBitacora(String msg){
        txaBitacora.append(msg + "\n");
    }
    
    public void writeLuchador(Luchador nuevo_luchador){
        if (lblimgLucha1.getIcon() == null){
            lblimgLucha1.setIcon(new javax.swing.ImageIcon(getClass().getResource(nuevo_luchador.getImagen())));
            
            lblPorcentaje1.setText(String.valueOf(nuevo_luchador.getPorcentaje()));
            lblNombre1.setText(nuevo_luchador.getNombre());
            lblGrupo1.setText(String.valueOf(nuevo_luchador.getGrupo()));
            lblPoder1.setText("PODER: " + nuevo_luchador.getPoder());
            lblResistencia1.setText("RESISTENCIA: " + nuevo_luchador.getResistencia());
            lblSanidad1.setText("SANIDAD: " + nuevo_luchador.getSanidad());
            client.getLuchadoresAgregadosPantalla().add(nuevo_luchador);
            return;
        }
        if (lblimgLucha2.getIcon() == null){
            lblimgLucha2.setIcon(new javax.swing.ImageIcon(getClass().getResource(nuevo_luchador.getImagen())));
            
            lblPorcentaje2.setText(String.valueOf(nuevo_luchador.getPorcentaje()));
            lblNombre2.setText(nuevo_luchador.getNombre());
            lblGrupo2.setText(String.valueOf(nuevo_luchador.getGrupo()));
            lblPoder2.setText("PODER: " + nuevo_luchador.getPoder());
            lblResistencia2.setText("RESISTENCIA: " + nuevo_luchador.getResistencia());
            lblSanidad2.setText("SANIDAD: " + nuevo_luchador.getSanidad());
            client.getLuchadoresAgregadosPantalla().add(nuevo_luchador);
            return;
        }
        if (lblimgLucha3.getIcon() == null){
            lblimgLucha3.setIcon(new javax.swing.ImageIcon(getClass().getResource(nuevo_luchador.getImagen())));
            
            lblPorcentaje3.setText(String.valueOf(nuevo_luchador.getPorcentaje()));
            lblNombre3.setText(nuevo_luchador.getNombre());
            lblGrupo3.setText(String.valueOf(nuevo_luchador.getGrupo()));
            lblPoder3.setText("PODER: " + nuevo_luchador.getPoder());
            lblResistencia3.setText("RESISTENCIA: " + nuevo_luchador.getResistencia());
            lblSanidad3.setText("SANIDAD: " + nuevo_luchador.getSanidad());
            client.getLuchadoresAgregadosPantalla().add(nuevo_luchador);
            return;
        }
        txaMessages.append("Ya se seleccionaron 3 luchadores");
    }
    
    public void writeAttack(String texto){
        txaAtaque.setText(texto);
    }
    
    public void writeEstado(int vida, int porcentaje1, int porcentaje2, int porcentaje3){
        if (vida > 100){
            lblVidaTotal.setText("Vida Total: " + 100 + "%");
        } else  {
            lblVidaTotal.setText("Vida Total: " + vida + "%");
        }
            // Arrays paralelos para simplificar el código repetido
            javax.swing.JLabel[] nombresOrigen = { lblNombre1, lblNombre2, lblNombre3 };
            int[] porcentajesOrigen = {porcentaje1, porcentaje2, porcentaje3 };

            javax.swing.JLabel[] nombresDestino = { lblNombreLEstado1, lblNombreLEstado2, lblNombreLEstado3 };
            javax.swing.JLabel[] porcentajesDestino = { lblPorLEstado1, lblPorLEstado2, lblPorLEstado3 };
            javax.swing.JLabel[] casillasDestino = { lblCasillasEstado1, lblCasillasEstado2, lblCasillasEstado3 };

            for (int i = 0; i < 3; i++) {
                String nombre = nombresOrigen[i].getText();
                int porcentaje = porcentajesOrigen[i];

                // cálculo correcto del porcentaje
                int casillas = (int)(600 * (porcentaje / 100.0));

                nombresDestino[i].setText(nombre);
                porcentajesDestino[i].setText(porcentaje + "%");
                casillasDestino[i].setText(casillas + " de " + 600 + " casillas");
            }
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlJuego = new javax.swing.JPanel();
        splitCentro = new javax.swing.JSplitPane();
        pnlMapa = new javax.swing.JPanel();
        scrBitacora = new javax.swing.JScrollPane();
        txaBitacora = new javax.swing.JTextArea();
        txfCommand = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        txaMessages = new javax.swing.JTextArea();
        btnSend = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txaAtaque = new javax.swing.JTextArea();
        lblAtaque = new javax.swing.JLabel();
        pnlEstadoActual = new javax.swing.JPanel();
        lblVidaTotal = new javax.swing.JLabel();
        pnlEstado1 = new javax.swing.JPanel();
        lblNombreLEstado1 = new javax.swing.JLabel();
        lblPorLEstado1 = new javax.swing.JLabel();
        lblCasillasEstado1 = new javax.swing.JLabel();
        pnlEstado2 = new javax.swing.JPanel();
        lblNombreLEstado2 = new javax.swing.JLabel();
        lblPorLEstado2 = new javax.swing.JLabel();
        lblCasillasEstado2 = new javax.swing.JLabel();
        pnlEstado3 = new javax.swing.JPanel();
        lblNombreLEstado3 = new javax.swing.JLabel();
        lblPorLEstado3 = new javax.swing.JLabel();
        lblCasillasEstado3 = new javax.swing.JLabel();
        pnlLuchador3 = new javax.swing.JPanel();
        lblimgLucha3 = new javax.swing.JLabel();
        lblSanidad3 = new javax.swing.JLabel();
        lblResistencia3 = new javax.swing.JLabel();
        lblPoder3 = new javax.swing.JLabel();
        lblGrupo3 = new javax.swing.JLabel();
        lblNombre3 = new javax.swing.JLabel();
        lblPorcentaje3 = new javax.swing.JLabel();
        lblporciento3 = new javax.swing.JLabel();
        pnlLuchador2 = new javax.swing.JPanel();
        lblimgLucha2 = new javax.swing.JLabel();
        lblSanidad2 = new javax.swing.JLabel();
        lblResistencia2 = new javax.swing.JLabel();
        lblPoder2 = new javax.swing.JLabel();
        lblGrupo2 = new javax.swing.JLabel();
        lblNombre2 = new javax.swing.JLabel();
        lblPorcentaje2 = new javax.swing.JLabel();
        lblporciento2 = new javax.swing.JLabel();
        pnlLuchador1 = new javax.swing.JPanel();
        lblPorcentaje1 = new javax.swing.JLabel();
        lblNombre1 = new javax.swing.JLabel();
        lblGrupo1 = new javax.swing.JLabel();
        lblPoder1 = new javax.swing.JLabel();
        lblResistencia1 = new javax.swing.JLabel();
        lblSanidad1 = new javax.swing.JLabel();
        lblimgLucha1 = new javax.swing.JLabel();
        lblporciento1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlJuego.setBackground(new java.awt.Color(153, 204, 255));
        pnlJuego.setPreferredSize(new java.awt.Dimension(1920, 1080));

        splitCentro.setResizeWeight(0.25);
        splitCentro.setToolTipText("");

        pnlMapa.setPreferredSize(new java.awt.Dimension(620, 420));

        javax.swing.GroupLayout pnlMapaLayout = new javax.swing.GroupLayout(pnlMapa);
        pnlMapa.setLayout(pnlMapaLayout);
        pnlMapaLayout.setHorizontalGroup(
            pnlMapaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 887, Short.MAX_VALUE)
        );
        pnlMapaLayout.setVerticalGroup(
            pnlMapaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 482, Short.MAX_VALUE)
        );

        splitCentro.setRightComponent(pnlMapa);

        txaBitacora.setEditable(false);
        txaBitacora.setColumns(20);
        txaBitacora.setRows(5);
        scrBitacora.setViewportView(txaBitacora);

        splitCentro.setLeftComponent(scrBitacora);

        txaMessages.setColumns(20);
        txaMessages.setRows(5);
        jScrollPane1.setViewportView(txaMessages);

        btnSend.setText("SEND");
        btnSend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendActionPerformed(evt);
            }
        });

        txaAtaque.setColumns(20);
        txaAtaque.setRows(5);
        jScrollPane2.setViewportView(txaAtaque);

        lblAtaque.setFont(new java.awt.Font("Eras Bold ITC", 1, 18)); // NOI18N
        lblAtaque.setText("RESULTADO DEL ATAQUE");

        lblNombreLEstado1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblPorLEstado1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblCasillasEstado1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout pnlEstado1Layout = new javax.swing.GroupLayout(pnlEstado1);
        pnlEstado1.setLayout(pnlEstado1Layout);
        pnlEstado1Layout.setHorizontalGroup(
            pnlEstado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEstado1Layout.createSequentialGroup()
                .addGroup(pnlEstado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlEstado1Layout.createSequentialGroup()
                        .addGap(120, 120, 120)
                        .addComponent(lblPorLEstado1, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlEstado1Layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addGroup(pnlEstado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCasillasEstado1, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNombreLEstado1, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(76, Short.MAX_VALUE))
        );
        pnlEstado1Layout.setVerticalGroup(
            pnlEstado1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEstado1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNombreLEstado1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblPorLEstado1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblCasillasEstado1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        lblNombreLEstado2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblPorLEstado2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblCasillasEstado2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout pnlEstado2Layout = new javax.swing.GroupLayout(pnlEstado2);
        pnlEstado2.setLayout(pnlEstado2Layout);
        pnlEstado2Layout.setHorizontalGroup(
            pnlEstado2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEstado2Layout.createSequentialGroup()
                .addContainerGap(76, Short.MAX_VALUE)
                .addGroup(pnlEstado2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEstado2Layout.createSequentialGroup()
                        .addGroup(pnlEstado2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblCasillasEstado2, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNombreLEstado2, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(70, 70, 70))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEstado2Layout.createSequentialGroup()
                        .addComponent(lblPorLEstado2, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(118, 118, 118))))
        );
        pnlEstado2Layout.setVerticalGroup(
            pnlEstado2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEstado2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNombreLEstado2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblPorLEstado2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                .addComponent(lblCasillasEstado2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );

        lblNombreLEstado3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblPorLEstado3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        lblCasillasEstado3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout pnlEstado3Layout = new javax.swing.GroupLayout(pnlEstado3);
        pnlEstado3.setLayout(pnlEstado3Layout);
        pnlEstado3Layout.setHorizontalGroup(
            pnlEstado3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEstado3Layout.createSequentialGroup()
                .addContainerGap(68, Short.MAX_VALUE)
                .addGroup(pnlEstado3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEstado3Layout.createSequentialGroup()
                        .addGroup(pnlEstado3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblCasillasEstado3, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblNombreLEstado3, javax.swing.GroupLayout.PREFERRED_SIZE, 219, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(66, 66, 66))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEstado3Layout.createSequentialGroup()
                        .addComponent(lblPorLEstado3, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(114, 114, 114))))
        );
        pnlEstado3Layout.setVerticalGroup(
            pnlEstado3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEstado3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNombreLEstado3, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblPorLEstado3, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblCasillasEstado3, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout pnlEstadoActualLayout = new javax.swing.GroupLayout(pnlEstadoActual);
        pnlEstadoActual.setLayout(pnlEstadoActualLayout);
        pnlEstadoActualLayout.setHorizontalGroup(
            pnlEstadoActualLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEstadoActualLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(pnlEstadoActualLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblVidaTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlEstadoActualLayout.createSequentialGroup()
                        .addComponent(pnlEstado1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(pnlEstado2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(pnlEstado3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlEstadoActualLayout.setVerticalGroup(
            pnlEstadoActualLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlEstadoActualLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblVidaTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlEstado1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlEstadoActualLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(pnlEstadoActualLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlEstado3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlEstado2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        pnlLuchador3.setBackground(new java.awt.Color(51, 204, 0));

        lblimgLucha3.setBackground(new java.awt.Color(0, 102, 153));
        lblimgLucha3.setOpaque(true);

        lblSanidad3.setText("N/A");

        lblResistencia3.setText("N/A");

        lblPoder3.setText("N/A");

        lblGrupo3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblGrupo3.setText("N/A");

        lblNombre3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombre3.setText("N/A");

        lblPorcentaje3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPorcentaje3.setText("N/A");

        lblporciento3.setText("%");

        javax.swing.GroupLayout pnlLuchador3Layout = new javax.swing.GroupLayout(pnlLuchador3);
        pnlLuchador3.setLayout(pnlLuchador3Layout);
        pnlLuchador3Layout.setHorizontalGroup(
            pnlLuchador3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLuchador3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblimgLucha3, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlLuchador3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblPoder3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblGrupo3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlLuchador3Layout.createSequentialGroup()
                        .addComponent(lblPorcentaje3, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblporciento3))
                    .addComponent(lblNombre3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSanidad3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblResistencia3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlLuchador3Layout.setVerticalGroup(
            pnlLuchador3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLuchador3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlLuchador3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlLuchador3Layout.createSequentialGroup()
                        .addGroup(pnlLuchador3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPorcentaje3)
                            .addComponent(lblporciento3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblNombre3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblGrupo3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblPoder3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblResistencia3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSanidad3))
                    .addComponent(lblimgLucha3, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlLuchador2.setBackground(new java.awt.Color(255, 204, 51));

        lblimgLucha2.setBackground(new java.awt.Color(0, 102, 153));
        lblimgLucha2.setOpaque(true);

        lblSanidad2.setText("N/A");

        lblResistencia2.setText("N/A");

        lblPoder2.setText("N/A");

        lblGrupo2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblGrupo2.setText("N/A");

        lblNombre2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombre2.setText("N/A");

        lblPorcentaje2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPorcentaje2.setText("N/A");

        lblporciento2.setText("%");

        javax.swing.GroupLayout pnlLuchador2Layout = new javax.swing.GroupLayout(pnlLuchador2);
        pnlLuchador2.setLayout(pnlLuchador2Layout);
        pnlLuchador2Layout.setHorizontalGroup(
            pnlLuchador2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLuchador2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblimgLucha2, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlLuchador2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlLuchador2Layout.createSequentialGroup()
                        .addComponent(lblSanidad2, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                        .addGap(47, 47, 47))
                    .addGroup(pnlLuchador2Layout.createSequentialGroup()
                        .addComponent(lblResistencia2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(pnlLuchador2Layout.createSequentialGroup()
                        .addComponent(lblPoder2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(pnlLuchador2Layout.createSequentialGroup()
                        .addComponent(lblGrupo2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(pnlLuchador2Layout.createSequentialGroup()
                        .addComponent(lblNombre2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(pnlLuchador2Layout.createSequentialGroup()
                        .addComponent(lblPorcentaje2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblporciento2)
                        .addContainerGap())))
        );
        pnlLuchador2Layout.setVerticalGroup(
            pnlLuchador2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLuchador2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlLuchador2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnlLuchador2Layout.createSequentialGroup()
                        .addGroup(pnlLuchador2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPorcentaje2)
                            .addComponent(lblporciento2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblNombre2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblGrupo2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblPoder2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblResistencia2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSanidad2))
                    .addComponent(lblimgLucha2, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pnlLuchador1.setBackground(new java.awt.Color(0, 153, 204));

        lblPorcentaje1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPorcentaje1.setText("N/A");

        lblNombre1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombre1.setText("N/A");

        lblGrupo1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblGrupo1.setText("N/A");

        lblPoder1.setText("N/A");

        lblResistencia1.setText("N/A");

        lblSanidad1.setText("N/A");

        lblimgLucha1.setBackground(new java.awt.Color(0, 102, 153));
        lblimgLucha1.setOpaque(true);

        lblporciento1.setText("%");

        javax.swing.GroupLayout pnlLuchador1Layout = new javax.swing.GroupLayout(pnlLuchador1);
        pnlLuchador1.setLayout(pnlLuchador1Layout);
        pnlLuchador1Layout.setHorizontalGroup(
            pnlLuchador1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLuchador1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblimgLucha1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlLuchador1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblNombre1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pnlLuchador1Layout.createSequentialGroup()
                        .addComponent(lblPorcentaje1, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblporciento1))
                    .addComponent(lblGrupo1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblPoder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblResistencia1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSanidad1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlLuchador1Layout.setVerticalGroup(
            pnlLuchador1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlLuchador1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pnlLuchador1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblimgLucha1, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlLuchador1Layout.createSequentialGroup()
                        .addGroup(pnlLuchador1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblPorcentaje1)
                            .addComponent(lblporciento1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblNombre1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblGrupo1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblPoder1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblResistencia1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSanidad1)))
                .addContainerGap(8, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnlJuegoLayout = new javax.swing.GroupLayout(pnlJuego);
        pnlJuego.setLayout(pnlJuegoLayout);
        pnlJuegoLayout.setHorizontalGroup(
            pnlJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlJuegoLayout.createSequentialGroup()
                .addGroup(pnlJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlJuegoLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pnlJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(pnlJuegoLayout.createSequentialGroup()
                                .addComponent(splitCentro, javax.swing.GroupLayout.PREFERRED_SIZE, 1195, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(pnlJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(pnlLuchador2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(pnlLuchador3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(pnlLuchador1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(pnlJuegoLayout.createSequentialGroup()
                                .addGroup(pnlJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(pnlJuegoLayout.createSequentialGroup()
                                        .addGap(21, 21, 21)
                                        .addComponent(lblAtaque)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(pnlEstadoActual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(pnlJuegoLayout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1291, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(pnlJuegoLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(txfCommand, javax.swing.GroupLayout.PREFERRED_SIZE, 1290, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSend, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(28, Short.MAX_VALUE))
        );
        pnlJuegoLayout.setVerticalGroup(
            pnlJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlJuegoLayout.createSequentialGroup()
                .addGroup(pnlJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(splitCentro, javax.swing.GroupLayout.PREFERRED_SIZE, 482, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlJuegoLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(pnlLuchador1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pnlLuchador2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(pnlLuchador3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlJuegoLayout.createSequentialGroup()
                        .addComponent(lblAtaque)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2))
                    .addComponent(pnlEstadoActual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlJuegoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txfCommand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSend))
                .addGap(39, 39, 39))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlJuego, javax.swing.GroupLayout.PREFERRED_SIZE, 1564, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(pnlJuego, javax.swing.GroupLayout.PREFERRED_SIZE, 902, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSendActionPerformed
            //obnter string del txf y quitar espacio
       String msg =  txfCommand.getText().trim();
       if (msg.length()>0){
            String args[] = CommandUtil.tokenizerArgs(msg);
            if (args.length > 0){
                Command comando = null;
                        // =================== COMANDO LOCAL: INFO fila col ===================
        if (args[0].equalsIgnoreCase("INFO")) {
            // Validar que ya exista un mapa
            if (client.getMapa() == null) {
                writeMessage("Aún no tienes mapa asignado. Espera a que todos estén READY (ALL_READY).");
                return;
            }

            // Validar cantidad de parámetros
            if (args.length != 3) {
                writeMessage("Uso: INFO <fila> <columna>\nEj: INFO 5 10");
                return;
            }

            // Validar que sean números
            if (!esValido(args[1]) || !esValido(args[2])) {
                writeMessage("Fila y columna deben ser números enteros.");
                return;
            }

            int fila = Integer.parseInt(args[1]);
            int col  = Integer.parseInt(args[2]);

            // Validar rango
            if (!client.getMapa().enRango(fila, col)) {
                writeMessage("Coordenadas fuera de rango. Fila 0-19, Columna 0-29.");
                return;
            }

            Casilla cas = client.getMapa().getCasilla(fila, col);

            // Línea principal de estado
            txaBitacora.append("Casilla ("+fila+","+col+"): "
                    + cas.getResumenEstado() + "\n");

            // Historial de eventos (si quieres verlo también)
            if (!cas.getHistorial().isEmpty()) {
                txaBitacora.append("  Historial:\n");
                for (String ev : cas.getHistorial()) {
                    txaBitacora.append("    - " + ev + "\n");
                }
            } else {
                txaBitacora.append("  (Sin eventos registrados en esta casilla)\n");
            }

            return; // NO se envía nada al servidor, es comando local
        }
        // ====================================================================

                // ---------- VALIDACIÓN READY ----------
                if (args[0].equalsIgnoreCase("READY")) {
                    int cantidad = client.getLuchadoresAgregadosPantalla().size();
                    if (cantidad != 3) {
                        this.writeMessage("Debes tener exactamente 3 luchadores para usar READY.");
                        // SI HAY MENOS DE 3 LUCHADORES NO ENVÍA EL COMANDO AL SERVER
                        return; 
                    } else {
                        comando = CommandFactory.getCommand(args);  
                    }
                }
                // --------------------------------------
                
                // ---------- VALIDACIÓN ALL_READY ----------
                
                if (args[0].equalsIgnoreCase("ALL_READY")) {
                    client.getRefFrame().writeMessage("El juego iniciara cuando todos esten READY.");
                }
                
                // ------------------------------------------
                
            // ---------- VALIDACIÓN ATTACK ----------
            if (args[0].equalsIgnoreCase("ATTACK")) {
                if (!validarAtaque(args)){
                    client.getRefFrame().writeMessage("Ataque invalido.");
                    return;
                }                   
                comando = CommandFactory.getCommand(args); 

                // 👇 Aplicar FORCE si está activo y el luchador coincide
                if (comando instanceof CommandAttack) {
                    if (client.isFuerzaPendiente() &&
                        args[1].equalsIgnoreCase(client.getLuchadorFuerza())) {

                        CommandAttack atk = (CommandAttack) comando;
                        double p = client.getFuerzaPorcentaje(); // 50, 75 o 100
                        double factor = 1.0 + (p / 100.0);       // 1.5, 1.75, 2.0

                        atk.setMultiplicadorDanio(factor);
                        client.consumirFuerza();

                        writeMessage("🔥 Fuerza aplicada al ataque de " + args[1]
                                + " (x" + factor + ").");
                    }
                }
            }

            // ---------- VALIDACIÓN HEAL / SHIELD / FORCE ----------
                if (args[0].equalsIgnoreCase("HEAL") ||
                    args[0].equalsIgnoreCase("SHIELD") ||
                    args[0].equalsIgnoreCase("FORCE")) {

                    if (args.length != 2) {
                        client.getRefFrame().writeMessage(
                                "Uso: " + args[0].toUpperCase() + " <nombreLuchador>");
                        return;
                    }

                    Luchador luchador = client.buscarLuchadorSeleccionado(args[1]);
                    if (luchador == null) {
                        client.getRefFrame().writeMessage(
                                "El luchador " + args[1] + " no está seleccionado o no existe.");
                        return;
                    }

                    comando = CommandFactory.getCommand(args);
                }

                // --------------------------------------
                
                // INYECTA DUEÑO EN FIGHTER
                if (args[0].equalsIgnoreCase("FIGHTER")) {
                    String[] args2 = java.util.Arrays.copyOf(args, args.length + 1);
                    args2[args.length] = client.name; // último parámetro = dueño
                    comando = CommandFactory.getCommand(args2);
                } else {
                    comando = CommandFactory.getCommand(args);
                }

                if (comando != null){
                    try {
                        client.objectSender.writeObject(comando);
                    } catch (IOException ex) {
                        // puedes loguear si quieres
                    }
                }else{
                    this.writeMessage("Error: comando desconocido");
                }
            }
        }
    }//GEN-LAST:event_btnSendActionPerformed
    
    public boolean validarAtaque(String[] args){
        //Valida que el luchador existe
        Luchador luchador = client.buscarLuchadorSeleccionado(args[1]);
        if (luchador == null){
            client.getRefFrame().writeMessage("El luchador " + args[1] + " no esta seleccionado o no existe.");
            return false;
        }
        
        //---------------------------------FISH_TELEPATHY--------------------------------
        
        //VALIDA LOS 3 ATAQUES de FISH_TELEPATHY
        if (luchador.getGrupo().equals(GrupoAtaque.FISH_TELEPATHY)){
            if (args[2].equals("cardumen") || args[2].equals("sharkAttack") || args[2].equals("pulp")){
                //Valida la cantidad de parametros
                if (args.length != 4){
                    client.getRefFrame().writeMessage("Cantidad de parametros incorrecta.\n"
                            + "Intente con ATTACK "+ luchador.getNombre() +" FISH_TELEPATHY ataque\n");
                    return false;
                }
                return true;
            }
            return false;
        }
        //---------------------------------------------------------------------------------
        

        
        //-----------------------------POSEIDON_TRIDENT--------------------------------
        // Valida los 3 ataques de POSEIDON TRIDENT
        if (luchador.getGrupo().equals(GrupoAtaque.POSEIDON_TRIDENT)) {
            String atk = args[2];
            
            //THREE LINES usa 3 casillas
            if (args[2].equals("threeLines")){  
                //Valida la cantidad de parametros
                if (args.length != 10){
                    client.getRefFrame().writeMessage("Cantidad de parametros incorrecta.\n"
                            + "Intente con ATTACK "+ luchador.getNombre() +" POSEIDON_TRIDENT ataque Xcasilla1 Ycasilla1 "
                                    + "Xcasilla2 Ycasilla2 Xcasilla3 Ycasilla3\n");
                    return false;
                }
                //Valida si las cordenadas son numeros
                if (!esValido(args[4]) || !esValido(args[5]) || !esValido(args[6]) || 
                        !esValido(args[7]) || !esValido(args[8]) || !esValido(args[9])){
                    client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
                    return false;
                }
                //Valida si las cordenadas son validas
                if (Integer.parseInt(args[4]) < 0 || Integer.parseInt(args[4]) > 19 || 
                        Integer.parseInt(args[5]) < 0 || Integer.parseInt(args[5]) > 29 ||
                        Integer.parseInt(args[6]) < 0 || Integer.parseInt(args[6]) > 19 || 
                        Integer.parseInt(args[7]) < 0 || Integer.parseInt(args[7]) > 29 ||
                        Integer.parseInt(args[8]) < 0 || Integer.parseInt(args[8]) > 19 || 
                        Integer.parseInt(args[9]) < 0 || Integer.parseInt(args[9]) > 29 ){
                    client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
                    return false;
                }
                return true;
            }
            
            // THREE LINES y CONTROL KRAKEN: usan coordenadas (x,y)
            if (atk.equals("controlKraken")) {
                if (args.length != 6) {
                    client.getRefFrame().writeMessage(
                        "Cantidad de parámetros incorrecta.\n" +
                        "Uso: ATTACK " + luchador.getNombre() +
                        " " + luchador.getGrupo() + " " + atk + " <objetivo> <x> <y>"
                    );
                    return false;
                }
                if (!esValido(args[4]) || !esValido(args[5])) {
                    client.getRefFrame().writeMessage("Utilice valores numéricos en los ejes.");
                    return false;
                }
                int x = Integer.parseInt(args[4]);
                int y = Integer.parseInt(args[5]);
                if (x < 0 || x > 19 || y < 0 || y > 29) {
                    client.getRefFrame().writeMessage("Utilice valores válidos en los ejes (0–19, 0–29).");
                    return false;
                }
                return true;
            }

            // THREE NUMBERS: 3 dígitos entre 0 y 9, distintos
            if (atk.equals("threeNumbers")) {
                if (args.length != 7) {
                    client.getRefFrame().writeMessage(
                        "Cantidad de parámetros incorrecta.\n" +
                        "Uso: ATTACK " + luchador.getNombre() +
                        " " + luchador.getGrupo() + " threeNumbers <objetivo> <n1> <n2> <n3>"
                    );
                    return false;
                }
                if (!esValido(args[4]) || !esValido(args[5]) || !esValido(args[6])) {
                    client.getRefFrame().writeMessage("Los números del tridente deben ser enteros entre 0 y 9.");
                    return false;
                }
                int n1 = Integer.parseInt(args[4]);
                int n2 = Integer.parseInt(args[5]);
                int n3 = Integer.parseInt(args[6]);

                if (n1 < 0 || n1 > 9 || n2 < 0 || n2 > 9 || n3 < 0 || n3 > 9) {
                    client.getRefFrame().writeMessage("Los números del tridente deben estar entre 0 y 9.");
                    return false;
                }
                if (n1 == n2 || n1 == n3 || n2 == n3) {
                    client.getRefFrame().writeMessage("Los 3 números del tridente deben ser distintos.");
                    return false;
                }
                return true;
            }
            return false;
        }
        //-------------------------------------------------------------------------------


        
        //---------------------------RELEASE_THE_KRAKEN-------------------------------------
        
        //VALIDA LOS 3 ATAQUES DE RELEASE THE KRAKEN
        if (luchador.getGrupo().equals(GrupoAtaque.RELEASE_THE_KRAKEN)){
            
            //VALIDA tentaculos con 10 parametros
            if (args[2].equals("tentaculos")){  
                //Valida la cantidad de parametros
                if (args.length != 10){
                    client.getRefFrame().writeMessage("Cantidad de parametros incorrecta.\n"
                            + "Intente con ATTACK "+ luchador.getNombre() +" RELEASE_THE_KRAKEN ataque Xcasilla1 Ycasilla1 "
                                    + "Xcasilla2 Ycasilla2 Xcasilla3 Ycasilla3\n");
                    return false;
                }
                //Valida si las cordenadas son numeros
                if (!esValido(args[4]) || !esValido(args[5]) || !esValido(args[6]) || 
                        !esValido(args[7]) || !esValido(args[8]) || !esValido(args[9])){
                    client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
                    return false;
                }
                //Valida si las cordenadas son validas
                if (Integer.parseInt(args[4]) < 0 || Integer.parseInt(args[4]) > 19 || 
                        Integer.parseInt(args[5]) < 0 || Integer.parseInt(args[5]) > 29 ||
                        Integer.parseInt(args[6]) < 0 || Integer.parseInt(args[6]) > 19 || 
                        Integer.parseInt(args[7]) < 0 || Integer.parseInt(args[7]) > 29 ||
                        Integer.parseInt(args[8]) < 0 || Integer.parseInt(args[8]) > 19 || 
                        Integer.parseInt(args[9]) < 0 || Integer.parseInt(args[9]) > 29 ){
                    client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
                    return false;
                }
                return true;
            }
            
            //VALIDA krakenBreath con 6 parametros
            if (args[2].equals("krakenBreath")){
                if (args.length != 6){
                    client.getRefFrame().writeMessage("Cantidad de parametros incorrecta.\n"
                            + "Intente con ATTACK "+ luchador.getNombre() +" RELEASE_THE_KRAKEN ataque ejex ejey\n");
                    return false;
                }
                //Valida si las cordenadas son numeros
                if (!esValido(args[4]) || !esValido(args[5])){
                    client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
                    return false;
                }
                //Valida si las cordenadas son validas
                if (Integer.parseInt(args[4]) < 0 || Integer.parseInt(args[4]) > 19 || 
                        Integer.parseInt(args[5]) < 0 || Integer.parseInt(args[5]) > 29 ){
                    client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
                    return false;
                }
                return true;
            }
            
            //VALIDA el ataque controlKraken que usa 4 parametros
            if (args[2].equals("releaseKraken")){
                //Valida la cantidad de parametros
                if (args.length < 4 || args.length > 4){
                    client.getRefFrame().writeMessage("Cantidad de parametros incorrecta.\n"
                            + "Intente con ATTACK "+ luchador.getNombre() +" RELEASE_THE_KRAKEN ataque\n");
                    return false;
                }
                return true;
            }
            return false;
        }
        //----------------------------------------------------------------------------------
        
//---------------------------THUNDERS_UNDER_THE_SEA-------------------------------------
        
// Valida los 3 ataques de THUNDERS UNDER THE SEA
if (luchador.getGrupo().equals(GrupoAtaque.THUNDERS_UNDER_THE_SEA)) {
    if (args[2].equals("thunderRain") || args[2].equals("poseidonThunders") || args[2].equals("eelAttack")) {
        // Valida la cantidad de parámetros
        if (args.length != 6){
            client.getRefFrame().writeMessage("Cantidad de parametros incorrecta.\n"
                    + "Intente con ATTACK "+ luchador.getNombre()
                    +" thunderRain|poseidonThunders|eelAttack objetivo ejex ejey\n");
            return false;
        }
        // Valida si las coordenadas son números
        if (!esValido(args[4]) || !esValido(args[5])) {
            client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
            return false;
        }
        // Valida si las coordenadas están en rango
        int x = Integer.parseInt(args[4]);
        int y = Integer.parseInt(args[5]);
        if (x < 0 || x > 19 || y < 0 || y > 29) {
            client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
            return false;
        }
        return true;   // ✅ AHORA SÍ, ATAQUE VÁLIDO
    }
    return false;
}
//----------------------------------------------------------------------------------

        
        //---------------------------UNDERSEA_FIRE-------------------------------------
        
        // Valida los 3 ataques de UNDERSEA FIRE
        if (luchador.getGrupo().equals(GrupoAtaque.UNDERSEA_FIRE)){
            if (args[2].equals("volcanoRaising") || args[2].equals("volcanoExplosion") || args[2].equals("thermalRush")){
                //Valida la cantidad de parametros
                if (args.length < 6 || args.length > 6){
                    client.getRefFrame().writeMessage("Cantidad de parametros incorrecta.\n"
                            + "Intente con ATTACK "+ luchador.getNombre() +" UNDERSEA_FIRE ataque ejex ejey\n");
                    return false;
                }
                //Valida si las cordenadas son numeros
                if (!esValido(args[4]) || !esValido(args[5])){
                    client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
                    return false;
                }
                //Valida si las cordenadas son validas
                if (Integer.parseInt(args[4]) < 0 || Integer.parseInt(args[4]) > 19 || 
                        Integer.parseInt(args[5]) < 0 || Integer.parseInt(args[5]) > 29 ){
                    client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
                    return false;
                }
                return true;
            }
            return false;
        }
        //----------------------------------------------------------------------------------
        
        //---------------------------WAVES_CONTROL-------------------------------------

        // Valida los 3 ataques de WAVES CONTROL
        if (luchador.getGrupo().equals(GrupoAtaque.WAVES_CONTROL)) {
            if (args[2].equals("swirlRaising") 
                    || args[2].equals("sendHumanGarbage") 
                    || args[2].equals("radioactiveRush")) {

                // Valida la cantidad de parametros
                if (args.length != 6) { // FIX: más claro que < 6 || > 6
                    client.getRefFrame().writeMessage("Cantidad de parametros incorrecta.\n"
                            + "Intente con ATTACK " + luchador.getNombre() 
                            + " WAVES_CONTROL ataque ejex ejey\n");
                    return false;
                }

                // Valida si las coordenadas son numeros
                if (!esValido(args[4]) || !esValido(args[5])) {
                    client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
                    return false;
                }

                int x = Integer.parseInt(args[4]);
                int y = Integer.parseInt(args[5]);

                // Valida si las coordenadas son validas
                if (x < 0 || x > 19 || y < 0 || y > 29) {
                    client.getRefFrame().writeMessage("Utilice valores validos en los ejes.");
                    return false;
                }

                return true; // FIX: ahora sí se acepta el ataque válido
            }
            return false;     // ataque de WAVES_CONTROL pero nombre incorrecto
        }
        return false;         // grupo distinto

    }
    
    public boolean esValido(String texto) {
        try {
            Integer.parseInt(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrameClient.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrameClient.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrameClient.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrameClient.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrameClient().setVisible(true);
            }
        });
    }

    
    private Cliente.MapPanel mapPanel;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnSend;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblAtaque;
    private javax.swing.JLabel lblCasillasEstado1;
    private javax.swing.JLabel lblCasillasEstado2;
    private javax.swing.JLabel lblCasillasEstado3;
    private javax.swing.JLabel lblGrupo1;
    private javax.swing.JLabel lblGrupo2;
    private javax.swing.JLabel lblGrupo3;
    private javax.swing.JLabel lblNombre1;
    private javax.swing.JLabel lblNombre2;
    private javax.swing.JLabel lblNombre3;
    private javax.swing.JLabel lblNombreLEstado1;
    private javax.swing.JLabel lblNombreLEstado2;
    private javax.swing.JLabel lblNombreLEstado3;
    private javax.swing.JLabel lblPoder1;
    private javax.swing.JLabel lblPoder2;
    private javax.swing.JLabel lblPoder3;
    private javax.swing.JLabel lblPorLEstado1;
    private javax.swing.JLabel lblPorLEstado2;
    private javax.swing.JLabel lblPorLEstado3;
    private javax.swing.JLabel lblPorcentaje1;
    private javax.swing.JLabel lblPorcentaje2;
    private javax.swing.JLabel lblPorcentaje3;
    private javax.swing.JLabel lblResistencia1;
    private javax.swing.JLabel lblResistencia2;
    private javax.swing.JLabel lblResistencia3;
    private javax.swing.JLabel lblSanidad1;
    private javax.swing.JLabel lblSanidad2;
    private javax.swing.JLabel lblSanidad3;
    private javax.swing.JLabel lblVidaTotal;
    private javax.swing.JLabel lblimgLucha1;
    private javax.swing.JLabel lblimgLucha2;
    private javax.swing.JLabel lblimgLucha3;
    private javax.swing.JLabel lblporciento1;
    private javax.swing.JLabel lblporciento2;
    private javax.swing.JLabel lblporciento3;
    private javax.swing.JPanel pnlEstado1;
    private javax.swing.JPanel pnlEstado2;
    private javax.swing.JPanel pnlEstado3;
    private javax.swing.JPanel pnlEstadoActual;
    private javax.swing.JPanel pnlJuego;
    private javax.swing.JPanel pnlLuchador1;
    private javax.swing.JPanel pnlLuchador2;
    private javax.swing.JPanel pnlLuchador3;
    private javax.swing.JPanel pnlMapa;
    private javax.swing.JScrollPane scrBitacora;
    private javax.swing.JSplitPane splitCentro;
    private javax.swing.JTextArea txaAtaque;
    private javax.swing.JTextArea txaBitacora;
    private javax.swing.JTextArea txaMessages;
    private javax.swing.JTextField txfCommand;
    // End of variables declaration//GEN-END:variables

    public void renderMapaEnPantalla(LogicaJuego.Mapa mapa, java.util.List<LogicaJuego.Luchador> luchadores) {
        System.out.println("[DEBUG] renderMapaEnPantalla llamado. Luchadores=" 
    + (luchadores==null?0:luchadores.size()));

    if (mapPanel == null) mapPanel = new Cliente.MapPanel();
    mapPanel.setData(mapa, luchadores);

    // pnlMapa y txaBitacora deben existir porque los agregaste con el GUI Builder
    pnlMapa.removeAll();
    pnlMapa.setLayout(new java.awt.BorderLayout());
    pnlMapa.add(mapPanel, java.awt.BorderLayout.CENTER);
    pnlMapa.revalidate();
    pnlMapa.repaint();

    txaBitacora.append("Mapa actualizado.\n");
    txaBitacora.append("Mapa actualizado (" 
    + mapa.getFilas()+"x"+mapa.getColumnas()+").\n");

   
}

    public int contarCasillasAsignadas(LogicaJuego.Mapa mapa) {
    int asignadas = 0;
    for (int r = 0; r < mapa.getFilas(); r++) {
        for (int c = 0; c < mapa.getColumnas(); c++) {
            LogicaJuego.Casilla cas = mapa.getCasilla(r, c);
            if (cas != null && cas.getPropietario() != null) asignadas++;
        }
    }
    return asignadas;
}

    public void bloquearComandos() {
    btnSend.setEnabled(false);
    txfCommand.setEnabled(false);
    writeMessage(" La partida ha terminado. Ya no puedes ingresar más comandos.");
}

}
