package paquete;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ejercicio9Calculadora extends JFrame {
    
    // Contenedores estructurales obligatorios
    private JFrame jfrPrincipal;
    private JPanel jpnPrincipal;
    
    private JLabel lblPantalla;
    
    // Variables de estado declaradas como atributos de clase (Ámbito correcto)
    private double primerOperando = 0;
    private double memoria = 0;
    private String operacionSeleccionada = "";
    private boolean inicioNuevoNumero = true;

    public Ejercicio9Calculadora() {
        jfrPrincipal = this;

        jfrPrincipal.setTitle("Calculadora");
        jfrPrincipal.setSize(320, 440);
        jfrPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrPrincipal.setLocationRelativeTo(null);

        Color colorGrisFondo = new Color(214, 214, 214);
        Color colorPantalla = new Color(245, 253, 213); 
        Color colorBotonGris = new Color(240, 240, 240);

        jpnPrincipal = new JPanel(new BorderLayout(0, 15));
        jpnPrincipal.setBackground(colorGrisFondo);
        jpnPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Pantalla
        lblPantalla = new JLabel("0 ", SwingConstants.RIGHT);
        lblPantalla.setFont(new Font("Arial", Font.PLAIN, 28));
        lblPantalla.setOpaque(true);
        lblPantalla.setBackground(colorPantalla);
        lblPantalla.setForeground(Color.BLACK);
        lblPantalla.setPreferredSize(new Dimension(0, 55));
        lblPantalla.setBorder(BorderFactory.createLoweredBevelBorder());
        jpnPrincipal.add(lblPantalla, BorderLayout.NORTH);

        // Teclado
        JPanel pnlTeclado = new JPanel(new GridBagLayout());
        pnlTeclado.setBackground(colorGrisFondo);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(4, 4, 4, 4); 
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        Font fuenteBotones = new Font("Arial", Font.PLAIN, 16);
        ManejadorBotones manejador = new ManejadorBotones();

        String[][] mapaBotones = {
            {"MC", "M+", "M-", "MR"},
            {"C", "±", "÷", "×"},
            {"7", "8", "9", "-"},
            {"4", "5", "6", "+"}
        };

        for (int fila = 0; fila < 4; fila++) {
            for (int col = 0; col < 4; col++) {
                JButton btn = new JButton(mapaBotones[fila][col]);
                btn.setFont(fuenteBotones);
                btn.setBackground(colorBotonGris);
                btn.setFocusPainted(false);
                btn.addActionListener(manejador);
                
                gbc.gridx = col;
                gbc.gridy = fila;
                pnlTeclado.add(btn, gbc);
            }
        }

        String[] fila4 = {"1", "2", "3"};
        for (int col = 0; col < 3; col++) {
            JButton btn = new JButton(fila4[col]);
            btn.setFont(fuenteBotones);
            btn.setBackground(colorBotonGris);
            btn.setFocusPainted(false);
            btn.addActionListener(manejador);
            
            gbc.gridx = col;
            gbc.gridy = 4;
            pnlTeclado.add(btn, gbc);
        }

        // Botón 0
        JButton btn0 = new JButton("0");
        btn0.setFont(fuenteBotones);
        btn0.setBackground(colorBotonGris);
        btn0.setFocusPainted(false);
        btn0.addActionListener(manejador);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        pnlTeclado.add(btn0, gbc);
        gbc.gridwidth = 1; 

        // Botón Coma
        JButton btnComa = new JButton(",");
        btnComa.setFont(fuenteBotones);
        btnComa.setBackground(colorBotonGris);
        btnComa.setFocusPainted(false);
        btnComa.addActionListener(manejador);
        gbc.gridx = 2;
        gbc.gridy = 5;
        pnlTeclado.add(btnComa, gbc);

        // Botón Igual
        JButton btnIgual = new JButton("=");
        btnIgual.setFont(fuenteBotones);
        btnIgual.setBackground(colorBotonGris);
        btnIgual.setFocusPainted(false);
        btnIgual.addActionListener(manejador);
        gbc.gridx = 3;
        gbc.gridy = 4;
        gbc.gridheight = 2;
        pnlTeclado.add(btnIgual, gbc);
        gbc.gridheight = 1; 

        jpnPrincipal.add(pnlTeclado, BorderLayout.CENTER);
        jfrPrincipal.add(jpnPrincipal);
    }

    // Métodos auxiliares de clase para evitar errores de ámbito en la clase interna
    private void mostrarResultado(double valor) {
        if (Double.isInfinite(valor) || Double.isNaN(valor)) {
            lblPantalla.setText("Error ");
            return;
        }
        if (valor == (long) valor) {
            lblPantalla.setText(String.format("%d ", (long) valor));
        } else {
            lblPantalla.setText(String.format("%s ", String.valueOf(valor).replace('.', ',')));
        }
    }

    private double getValorPantalla() {
        String texto = lblPantalla.getText().trim().replace(',', '.');
        if (texto.equals("Error") || texto.isEmpty()) {
            return 0;
        }
        return Double.parseDouble(texto);
    }

    // CLASE INTERNA: Manejador de eventos limpio y estructurado
    private class ManejadorBotones implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String comando = e.getActionCommand();
            String textoActual = lblPantalla.getText().trim();

            if (textoActual.equals("Error") && !comando.equals("C")) {
                return;
            }

            // Dígitos y Coma
            if ((comando.charAt(0) >= '0' && comando.charAt(0) <= '9') || comando.equals(",")) {
                if (inicioNuevoNumero) {
                    if (comando.equals(",")) {
                        lblPantalla.setText("0, ");
                    } else {
                        lblPantalla.setText(comando + " ");
                    }
                    inicioNuevoNumero = false;
                } else {
                    if (comando.equals(",")) {
                        if (!textoActual.contains(",")) {
                            lblPantalla.setText(textoActual + ", ");
                        }
                    } else {
                        if (textoActual.equals("0")) {
                            lblPantalla.setText(comando + " ");
                        } else {
                            lblPantalla.setText(textoActual + comando + " ");
                        }
                    }
                }
            } 
            // Limpiar (C)
            else if (comando.equals("C")) {
                lblPantalla.setText("0 ");
                primerOperando = 0;
                operacionSeleccionada = "";
                inicioNuevoNumero = true;
            } 
            // Signo (±)
            else if (comando.equals("±")) {
                double val = getValorPantalla();
                if (val != 0) {
                    mostrarResultado(-val);
                }
            } 
            // Memoria
            else if (comando.startsWith("M")) {
                double valActual = getValorPantalla();
                switch (comando) {
                    case "MC": memoria = 0; break;
                    case "MR": mostrarResultado(memoria); inicioNuevoNumero = true; break;
                    case "M+": memoria += valActual; inicioNuevoNumero = true; break;
                    case "M-": memoria -= valActual; inicioNuevoNumero = true; break;
                }
            }
            // Operadores
            else if (comando.equals("+") || comando.equals("-") || comando.equals("×") || comando.equals("÷")) {
                primerOperando = getValorPantalla();
                operacionSeleccionada = comando;
                inicioNuevoNumero = true;
            } 
            // Ejecución (=)
            else if (comando.equals("=")) {
                if (!operacionSeleccionada.isEmpty()) {
                    double segundoOperando = getValorPantalla();
                    double resultado = 0;
                    boolean divisionPorCero = false; // Variable local aislada correctamente

                    switch (operacionSeleccionada) {
                        case "+": resultado = primerOperando + segundoOperando; break;
                        case "-": resultado = primerOperando - segundoOperando; break;
                        case "×": resultado = primerOperando * segundoOperando; break;
                        case "÷": 
                            if (segundoOperando != 0) {
                                resultado = primerOperando / segundoOperando;
                            } else {
                                divisionPorCero = true;
                            } 
                            break;
                    }

                    if (divisionPorCero) {
                        lblPantalla.setText("Error ");
                    } else {
                        mostrarResultado(resultado);
                        primerOperando = resultado;
                    }
                    operacionSeleccionada = "";
                    inicioNuevoNumero = true;
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Ejercicio9Calculadora().setVisible(true);
        });
    }
}
