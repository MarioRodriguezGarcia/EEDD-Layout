package paquete;

import javax.swing.*;
import java.awt.*;

public class Ejercicio1BorderLayout extends JFrame {
    
    private JFrame jfrPrincipal;
    private JPanel jpnPrincipal;

    public Ejercicio1BorderLayout() {
        jfrPrincipal = this;
        
        jfrPrincipal.setTitle("BorderLayout");
        jfrPrincipal.setSize(400, 250);
        jfrPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrPrincipal.setLocationRelativeTo(null);
        
        // Inicializar el panel principal con BorderLayout y márgenes de 5 píxeles
        jpnPrincipal = new JPanel(new BorderLayout(5, 5));
        
        // Crear botones con colores específicos
        JButton btnNorte = new JButton("Norte");
        btnNorte.setBackground(Color.YELLOW);
        
        JButton btnSur = new JButton("Sur");
        btnSur.setBackground(Color.GREEN);
        
        JButton btnEste = new JButton("Este");
        btnEste.setBackground(Color.BLUE);
        btnEste.setForeground(Color.BLACK);
        
        JButton btnOeste = new JButton("Oeste");
        btnOeste.setBackground(Color.RED);
        btnOeste.setForeground(Color.BLACK);
        
        JButton btnCentro = new JButton("Centro");
        btnCentro.setBackground(new Color(233, 157, 126));

        // Añadir los botones al panel principal en sus regiones correspondientes
        jpnPrincipal.add(btnNorte, BorderLayout.NORTH);
        jpnPrincipal.add(btnSur, BorderLayout.SOUTH);
        jpnPrincipal.add(btnEste, BorderLayout.EAST);
        jpnPrincipal.add(btnOeste, BorderLayout.WEST);
        jpnPrincipal.add(btnCentro, BorderLayout.CENTER);
        
        // Añadir jpnPrincipal a jfrPrincipal
        jfrPrincipal.add(jpnPrincipal);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ejercicio1BorderLayout().setVisible(true));
    }
}
