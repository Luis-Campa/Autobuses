package com.company.viajeautobus;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    private Autobus autobus;
    private JButton[] botonesAsientos;
    private JLabel lblTerminal;

    public Main(Autobus autobus) {
        this.autobus = autobus;
        setTitle("Distribución de Asientos - Autobús Sonora");
        setSize(520, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // blanco y azul
        getContentPane().setBackground(Color.WHITE);

        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Color.WHITE);

        lblTerminal = new JLabel("Terminal actual: " + autobus.getRuta().getTerminalActual(), SwingConstants.CENTER);
        lblTerminal.setFont(new Font("Arial", Font.BOLD, 18));
        lblTerminal.setForeground(new Color(10,70,160));
        panelPrincipal.add(lblTerminal, BorderLayout.NORTH);

        JPanel panelCenter = new JPanel(new BorderLayout());
        panelCenter.setBackground(Color.WHITE);

        JPanel panelAsientos = new JPanel(new GridLayout(5, 4, 15, 15));
        panelAsientos.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelAsientos.setBackground(Color.WHITE);

        botonesAsientos = new JButton[20];

        for (int i = 0; i < 20; i++) {
            int numeroAsiento = i + 1;
            JButton asiento = new JButton(String.valueOf(numeroAsiento));
            asiento.setFont(new Font("Arial", Font.BOLD, 14));
            asiento.setFocusPainted(false);
            asiento.setBackground(new Color(200,230,255)); // azul claro disponible
            final int seatNum = numeroAsiento;
            asiento.addActionListener(e -> onClickAsiento(seatNum));
            botonesAsientos[i] = asiento;
            panelAsientos.add(asiento);
        }

        panelCenter.add(panelAsientos, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(Color.WHITE);
        JButton btnAvanzar = new JButton("Avanzar terminal");
        btnAvanzar.setBackground(new Color(10,70,160));
        btnAvanzar.setForeground(Color.WHITE);
        panelBotones.add(btnAvanzar);

        JButton btnReporte = new JButton("Mostrar reporte (terminal)");
        btnReporte.setBackground(new Color(10,70,160));
        btnReporte.setForeground(Color.WHITE);
        btnReporte.addActionListener(e -> autobus.mostrarReporteFinal());
        panelBotones.add(btnReporte);

        panelCenter.add(panelBotones, BorderLayout.SOUTH);

        panelPrincipal.add(panelCenter, BorderLayout.CENTER);

        add(panelPrincipal);

        // Fix avanzar button action to advance once and release seats
        btnAvanzar.addActionListener(e -> {
            int bajaron = autobus.avanzarTerminal();
            lblTerminal.setText("Terminal actual: " + autobus.getRuta().getTerminalActual());
            actualizarAsientos();
        });

        actualizarAsientos();
        setVisible(true);
    }

    private void onClickAsiento(int numero) {
        Asiento a = autobus.getAsientos()[numero-1];
        if (!a.estaDisponible()) {
            JOptionPane.showMessageDialog(this, "Asiento ocupado por: " + a.getPasajero().getNombre());
            return;
        }
        // Formulario venta
        String nombre = JOptionPane.showInputDialog(this, "Nombre del pasajero:");
        if (nombre == null || nombre.trim().isEmpty()) return;
        // elegir destino de lista posterior
        String[] terminals = autobus.getRuta().getTerminales();
        int origenIdx = autobus.getRuta().getIndiceActual();
        String[] opciones = new String[terminals.length - 1 - origenIdx];
        for (int i = origenIdx+1, j=0; i < terminals.length; i++, j++) opciones[j]=terminals[i];
        String destino = (String) JOptionPane.showInputDialog(this, "Destino:", "Seleccionar",
                JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
        if (destino == null) return;
        // confirm price
        int destIdx = -1;
        String[] t = autobus.getRuta().getTerminales();
        for (int i=0;i<t.length;i++) if (t[i].equalsIgnoreCase(destino)) destIdx=i;
        double precio = autobus.getRuta().calcularPrecio(autobus.getRuta().getIndiceActual(), destIdx);
        int confirm = JOptionPane.showConfirmDialog(this, "Precio: $" + precio + "\nConfirmar venta?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;
        boolean exito = autobus.venderBoleto(nombre, destino, numero);
        if (exito) actualizarAsientos();
    }

    private void actualizarAsientos() {
        Asiento[] as = autobus.getAsientos();
        for (int i = 0; i < as.length; i++) {
            if (as[i].estaDisponible()) {
                botonesAsientos[i].setBackground(new Color(200,230,255));
                botonesAsientos[i].setForeground(Color.BLACK);
            } else {
                botonesAsientos[i].setBackground(new Color(10,70,160));
                botonesAsientos[i].setForeground(Color.WHITE);
            }
        }
    }

    public static void main(String[] args) {
    Autobus autobus = new Autobus();
    SwingUtilities.invokeLater(() -> new Main(autobus));
}
}
