package paquete;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejercicio6Promedio extends JFrame {
    
    // Declaración de los componentes principales sugeridos
    private JFrame jfrPrincipal;
    private JPanel jpnPrincipal;
    
    private JTextField txtParcial1;
    private JTextField txtParcial2;
    private JTextField txtParcial3;

    public Ejercicio6Promedio() {
        // Asignamos la referencia de esta misma ventana a jfrPrincipal
        jfrPrincipal = this;

        jfrPrincipal.setTitle("Promedio");
        jfrPrincipal.setSize(400, 400);
        jfrPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrPrincipal.setLocationRelativeTo(null);

        // Color de fondo magenta
        Color colorMagenta = new Color(255, 0, 255);

        // Inicializar el panel principal con GridBagLayout para centrar el formulario
        jpnPrincipal = new JPanel(new GridBagLayout());
        jpnPrincipal.setBackground(colorMagenta);

        // Panel interno para el formulario
        JPanel pnlFormulario = new JPanel(new GridBagLayout());
        pnlFormulario.setBackground(colorMagenta);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;

        Font fuenteEtiquetas = new Font("Arial", Font.PLAIN, 14);

        // Parcial 1
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 6, 0, 6); 
        JLabel lblParcial1 = new JLabel("Parcial 1 ");
        lblParcial1.setFont(fuenteEtiquetas);
        pnlFormulario.add(lblParcial1, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        txtParcial1 = new JTextField(9); 
        txtParcial1.setFont(fuenteEtiquetas);
        txtParcial1.setMargin(new Insets(4, 4, 4, 4)); 
        pnlFormulario.add(txtParcial1, gbc);

        // Parcial 2
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 6, 0, 6);
        JLabel lblParcial2 = new JLabel("Parcial 2 ");
        lblParcial2.setFont(fuenteEtiquetas);
        pnlFormulario.add(lblParcial2, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        txtParcial2 = new JTextField(9);
        txtParcial2.setFont(fuenteEtiquetas);
        txtParcial2.setMargin(new Insets(4, 4, 4, 4));
        pnlFormulario.add(txtParcial2, gbc);

        // Parcial 3
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 6, 0, 6);
        JLabel lblParcial3 = new JLabel("Parcial 3 ");
        lblParcial3.setFont(fuenteEtiquetas);
        pnlFormulario.add(lblParcial3, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        txtParcial3 = new JTextField(9);
        txtParcial3.setFont(fuenteEtiquetas);
        txtParcial3.setMargin(new Insets(4, 4, 4, 4));
        pnlFormulario.add(txtParcial3, gbc);

        // Botón Calcular
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(35, 6, 0, 6); 
        gbc.fill = GridBagConstraints.NONE; 
        gbc.anchor = GridBagConstraints.CENTER;
        
        JButton btnCalcular = new JButton("Calcular");
        btnCalcular.setFont(new Font("Arial", Font.PLAIN, 13));
        btnCalcular.setMargin(new Insets(6, 16, 6, 16)); 
        
        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double n1 = Double.parseDouble(txtParcial1.getText());
                    double n2 = Double.parseDouble(txtParcial2.getText());
                    double n3 = Double.parseDouble(txtParcial3.getText());
                    double promedio = (n1 + n2 + n3) / 3.0;
                    JOptionPane.showMessageDialog(jfrPrincipal, 
                            String.format("El promedio es: %.2f", promedio), 
                            "Resultado", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(jfrPrincipal, 
                            "Por favor, introduce números válidos.", 
                            "Error de datos", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        pnlFormulario.add(btnCalcular, gbc);

        // Añadir el formulario interno al panel principal
        jpnPrincipal.add(pnlFormulario);
        
        // Añadir jpnPrincipal a jfrPrincipal
        jfrPrincipal.add(jpnPrincipal);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Ejercicio6Promedio().setVisible(true);
        });
    }
}
