package paquete;

import javax.swing.*;
import java.awt.*;

public class Ejercicio5TresPaneles extends JFrame {

    // Declaración de los componentes principales sugeridos
    private JFrame jfrPrincipal;
    private JPanel jpnPrincipal;

    public Ejercicio5TresPaneles() {
        // Asignamos la referencia de esta misma ventana a jfrPrincipal
        jfrPrincipal = this;

        jfrPrincipal.setTitle("Ventana Tres Paneles");
        jfrPrincipal.setSize(350, 400);
        jfrPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrPrincipal.setLocationRelativeTo(null);

        // Definición exacta de los colores de la imagen
        Color colorCelesteSuperior = new Color(174, 237, 246);
        Color colorAzulCentral = new Color(97, 137, 216);
        Color colorMoradoInferior = new Color(209, 153, 233);
        Color colorAmarilloBoton = new Color(254, 222, 23);

        // Inicializar el panel principal con BorderLayout
        jpnPrincipal = new JPanel(new BorderLayout());

        // 1. PANEL SUPERIOR (Celeste)
        JPanel pnlSuperior = new JPanel();
        pnlSuperior.setBackground(colorCelesteSuperior);
        pnlSuperior.setPreferredSize(new Dimension(350, 90));

        // 2. PANEL CENTRAL (Azul oscuro con botones amarillos)
        JPanel pnlCentral = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 40));
        pnlCentral.setBackground(colorAzulCentral);

        // Configuración de la fuente en negrita
        Font fuenteBotones = new Font("Arial", Font.BOLD, 18);

        JButton btn1 = new JButton("Botón 1");
        btn1.setFont(fuenteBotones);
        btn1.setBackground(colorAmarilloBoton);
        btn1.setForeground(Color.BLACK); // Texto negro
        btn1.setFocusPainted(false);

        JButton btn2 = new JButton("Botón 2");
        btn2.setFont(fuenteBotones);
        btn2.setBackground(colorAmarilloBoton);
        btn2.setForeground(Color.BLACK);
        btn2.setFocusPainted(false);

        pnlCentral.add(btn1);
        pnlCentral.add(btn2);

        // 3. PANEL INFERIOR (Morado)
        JPanel pnlInferior = new JPanel();
        pnlInferior.setBackground(colorMoradoInferior);
        pnlInferior.setPreferredSize(new Dimension(350, 90));

        // Añadimos los tres paneles al contenedor jpnPrincipal
        jpnPrincipal.add(pnlSuperior, BorderLayout.NORTH);
        jpnPrincipal.add(pnlCentral, BorderLayout.CENTER);
        jpnPrincipal.add(pnlInferior, BorderLayout.SOUTH);

        // Añadir jpnPrincipal a jfrPrincipal
        jfrPrincipal.add(jpnPrincipal);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Ejercicio5TresPaneles().setVisible(true);
        });
    }
}
