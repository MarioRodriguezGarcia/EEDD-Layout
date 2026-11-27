package paquete;

import javax.swing.*;
import java.awt.*;

public class Ejercicio2DemostraciónporINFORUX extends JFrame {

    private JFrame jfrPrincipal;
    private JPanel jpnPrincipal;

    public Ejercicio2DemostraciónporINFORUX() {
        jfrPrincipal = this;
        
        jfrPrincipal.setTitle("Demostracion por INFORUX");
        jfrPrincipal.setSize(400, 360);
        jfrPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrPrincipal.setLocationRelativeTo(null);
        
        // Inicializar el panel principal con BorderLayout
        jpnPrincipal = new JPanel(new BorderLayout());
        
        // 1. REGIÓN NORTE: Título de la aplicación
        JLabel lblTitulo = new JLabel("Demostracion por INFORUX", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        jpnPrincipal.add(lblTitulo, BorderLayout.NORTH);
        
        // 2. REGIÓN OESTE (IZQUIERDA): Mitad botones, mitad bloque Rojo
        JPanel pnlOeste = new JPanel(new GridLayout(2, 1));
        pnlOeste.setPreferredSize(new Dimension(80, 0));
        
        JPanel pnlBotonesIzq = new JPanel(new GridLayout(3, 1));
        pnlBotonesIzq.add(new JButton("Izq1"));
        pnlBotonesIzq.add(new JButton("Izq2"));
        pnlBotonesIzq.add(new JButton("Izq3"));
        pnlOeste.add(pnlBotonesIzq);
        
        JPanel pnlRojo = new JPanel();
        pnlRojo.setBackground(Color.RED);
        pnlOeste.add(pnlRojo);
        
        jpnPrincipal.add(pnlOeste, BorderLayout.WEST);
        
        // 3. REGIÓN ESTE (DERECHA): Mitad botones, mitad bloque Azul
        JPanel pnlEste = new JPanel(new GridLayout(2, 1));
        pnlEste.setPreferredSize(new Dimension(80, 0));
        
        JPanel pnlBotonesDer = new JPanel(new GridLayout(3, 1));
        pnlBotonesDer.add(new JButton("Der1"));
        pnlBotonesDer.add(new JButton("Der2"));
        pnlBotonesDer.add(new JButton("Der3"));
        pnlEste.add(pnlBotonesDer);
        
        JPanel pnlAzul = new JPanel();
        pnlAzul.setBackground(Color.BLUE);
        pnlEste.add(pnlAzul);
        
        jpnPrincipal.add(pnlEste, BorderLayout.EAST);
        
        // 4. REGIÓN CENTRAL: Campo de texto blanco expandido
        JTextField txtCentro = new JTextField("jTextField");
        txtCentro.setBackground(Color.WHITE);
        txtCentro.setEditable(false);
        txtCentro.setBorder(BorderFactory.createCompoundBorder(
                txtCentro.getBorder(), 
                BorderFactory.createEmptyBorder(0, 5, 0, 0)
        ));
        jpnPrincipal.add(txtCentro, BorderLayout.CENTER);
        
        // 5. REGIÓN SUR: Panel verde corrido de lado a lado con botones
        JPanel pnlSur = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
        pnlSur.setBackground(Color.GREEN);
        
        JButton btnAceptar = new JButton("Aceptar");
        JButton btnCancelar = new JButton("Cancelar");
        pnlSur.add(btnAceptar);
        pnlSur.add(btnCancelar);
        
        jpnPrincipal.add(pnlSur, BorderLayout.SOUTH);

        // Añadir jpnPrincipal a jfrPrincipal
        jfrPrincipal.add(jpnPrincipal);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ejercicio2DemostraciónporINFORUX().setVisible(true));
    }
}
