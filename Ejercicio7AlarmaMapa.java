package paquete;

import javax.swing.*;
import java.awt.*;

public class Ejercicio7AlarmaMapa extends JFrame {


    // Declaración de los componentes principales sugeridos
    private JFrame jfrPrincipal;
    private JPanel jpnPrincipal;

    public Ejercicio7AlarmaMapa() {
        // Asignamos la referencia de esta misma ventana a jfrPrincipal
        jfrPrincipal = this;

        jfrPrincipal.setTitle("Alarm & Map View");
        jfrPrincipal.setSize(550, 300);
        jfrPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrPrincipal.setLocationRelativeTo(null);

        // Paleta de colores exacta de la imagen
        Color colorNegroFondo = new Color(0, 0, 0);
        Color colorGrisMapa = new Color(133, 133, 133);
        Color colorRojoTexto = new Color(160, 10, 15);
        Color colorGrisTextoApagado = new Color(90, 90, 90);

        // Inicializar el panel principal con BorderLayout
        jpnPrincipal = new JPanel(new BorderLayout());

        // 1. PANEL LATERAL IZQUIERDO (Controles)
        JPanel pnlLateral = new JPanel();
        pnlLateral.setBackground(colorNegroFondo);
        pnlLateral.setPreferredSize(new Dimension(160, 300));
        // Usamos BoxLayout para apilar los elementos verticalmente
        pnlLateral.setLayout(new BoxLayout(pnlLateral, BoxLayout.Y_AXIS));
        pnlLateral.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Fuentes
        Font fuenteEtiquetas = new Font("Arial", Font.BOLD, 11);
        Font fuenteValores = new Font("Arial", Font.BOLD, 15);

        // Componentes del panel lateral alineados a la izquierda
        JLabel lblAlarmDerive = new JLabel("Alarm Derive:");
        lblAlarmDerive.setForeground(colorGrisTextoApagado);
        lblAlarmDerive.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Cuadro blanco con el valor "60"
        JPanel pnlContenedor60 = new JPanel(new GridBagLayout());
        pnlContenedor60.setBackground(Color.WHITE);
        pnlContenedor60.setMaximumSize(new Dimension(140, 45));
        pnlContenedor60.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel lbl60 = new JLabel("60");
        lbl60.setFont(new Font("Arial", Font.PLAIN, 22));
        lbl60.setForeground(Color.BLACK);
        pnlContenedor60.add(lbl60);

        JLabel lblDerive = new JLabel("Derive:");
        lblDerive.setForeground(colorGrisTextoApagado);
        lblDerive.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblValor25m = new JLabel("25m");
        lblValor25m.setFont(fuenteValores);
        lblValor25m.setForeground(colorRojoTexto);
        lblValor25m.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblPosition = new JLabel("Position:");
        lblPosition.setForeground(colorGrisTextoApagado);
        lblPosition.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblLatLon = new JLabel("Lat: , Lon: ");
        lblLatLon.setFont(fuenteValores);
        lblLatLon.setForeground(colorRojoTexto);
        lblLatLon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton btnSetAlarm = new JButton("Set Alarm");
        btnSetAlarm.setFont(fuenteEtiquetas);
        btnSetAlarm.setMaximumSize(new Dimension(140, 35));
        btnSetAlarm.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnSetAlarm.setFocusPainted(false);

        // Añadir elementos al panel lateral metiendo espacios verticales rígidos (Struts)
        pnlLateral.add(lblAlarmDerive);
        pnlLateral.add(Box.createVerticalStrut(5));
        pnlLateral.add(pnlContenedor60);
        pnlLateral.add(Box.createVerticalStrut(12));
        pnlLateral.add(lblDerive);
        pnlLateral.add(Box.createVerticalStrut(5));
        pnlLateral.add(lblValor25m);
        pnlLateral.add(Box.createVerticalStrut(12));
        pnlLateral.add(lblPosition);
        pnlLateral.add(Box.createVerticalStrut(5));
        pnlLateral.add(lblLatLon);
        pnlLateral.add(Box.createVerticalGlue()); // Empuja el botón hacia la parte inferior
        pnlLateral.add(btnSetAlarm);


        // 2. PANEL DERECHO (MapView)
        JPanel pnlMapaOuter = new JPanel(new BorderLayout());
        pnlMapaOuter.setBackground(colorNegroFondo);
        pnlMapaOuter.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 10));

        // Panel interno gris que representa la pantalla del mapa
        JPanel pnlMapaGris = new JPanel(new BorderLayout());
        pnlMapaGris.setBackground(colorGrisMapa);

        // Texto central "MapView"
        JLabel lblMapView = new JLabel("MapView", SwingConstants.CENTER);
        lblMapView.setFont(new Font("Arial", Font.PLAIN, 16));
        lblMapView.setForeground(colorGrisTextoApagado);
        pnlMapaGris.add(lblMapView, BorderLayout.CENTER);

        // Subpanel superior derecho dentro del mapa para la mini-etiqueta roja "101"
        JPanel pnlTopRightMapa = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        pnlTopRightMapa.setOpaque(false);
        JLabel lbl101 = new JLabel("101");
        lbl101.setFont(new Font("Arial", Font.BOLD, 12));
        lbl101.setForeground(colorRojoTexto);
        pnlTopRightMapa.add(lbl101);
        
        pnlMapaGris.add(pnlTopRightMapa, BorderLayout.NORTH);
        pnlMapaOuter.add(pnlMapaGris, BorderLayout.CENTER);


        // Ensamblar los bloques secundarios en jpnPrincipal
        jpnPrincipal.add(pnlLateral, BorderLayout.WEST);
        jpnPrincipal.add(pnlMapaOuter, BorderLayout.CENTER);

        // Añadir el contenedor unificado jpnPrincipal a jfrPrincipal
        jfrPrincipal.add(jpnPrincipal);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Ejercicio7AlarmaMapa().setVisible(true);
        });
    }
}

