package paquete;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Ejercicio8ChatRoom extends JFrame {
    
    // Declaración de los componentes principales sugeridos
    private JFrame jfrPrincipal;
    private JPanel jpnPrincipal;
    
    // Variables para gestionar el movimiento de la ventana
    private int mouseX;
    private int mouseY;

    public Ejercicio8ChatRoom() {
        // Asignamos la referencia de esta misma ventana a jfrPrincipal
        jfrPrincipal = this;

        // Desactivamos la barra nativa para pintar el marco rosa completo
        jfrPrincipal.setUndecorated(true);
        jfrPrincipal.setSize(450, 220);
        jfrPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrPrincipal.setLocationRelativeTo(null);

        // Paleta cromática exacta de la imagen (rosa terracota más claro)
        Color colorBordeRosa = new Color(188, 108, 108);
        Color colorRosaClaro = new Color(225, 160, 160);
        Color colorRosaOscuro = new Color(120, 65, 65);
        Color colorFondoGrisPrincipal = new Color(213, 196, 186);
        Color colorCajasTexto = new Color(243, 230, 218);
        Color colorBotonGris = new Color(225, 210, 202);

        // Borde 3D clásico en el tono rosa terracota de la ventana
        Border bordeRelieveRosa = BorderFactory.createBevelBorder(
                BevelBorder.RAISED, colorRosaClaro, colorRosaOscuro
        );

        // Inicializar el panel principal con BorderLayout y marco exterior completo
        jpnPrincipal = new JPanel(new BorderLayout());
        jpnPrincipal.setBackground(colorBordeRosa);
        jpnPrincipal.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createCompoundBorder(
                        bordeRelieveRosa,
                        BorderFactory.createEmptyBorder(3, 3, 3, 3)
                )
        ));

        // 2. Barra de Título Personalizada Retro
        JPanel pnlBarraTitulo = new JPanel(new BorderLayout());
        pnlBarraTitulo.setBackground(colorBordeRosa);
        pnlBarraTitulo.setPreferredSize(new Dimension(450, 26));
        pnlBarraTitulo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 1),
                bordeRelieveRosa
        ));
        
        // Eventos para poder mover la ventana al arrastrar la barra
        pnlBarraTitulo.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                mouseX = e.getX();
                mouseY = e.getY();
            }
        });
        pnlBarraTitulo.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                int x = e.getXOnScreen();
                int y = e.getYOnScreen();
                jfrPrincipal.setLocation(x - mouseX, y - mouseY);
            }
        });

        // Botón Minimizar (Extremo Izquierdo)
        JPanel pnlIzquierda = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 1));
        pnlIzquierda.setOpaque(false);
        JButton btnMinimizar = new JButton("_");
        btnMinimizar.setFont(new Font("Arial", Font.BOLD, 9));
        btnMinimizar.setPreferredSize(new Dimension(20, 20));
        btnMinimizar.setMargin(new Insets(0, 0, 0, 0));
        btnMinimizar.setFocusPainted(false);
        btnMinimizar.setBackground(colorBordeRosa);
        btnMinimizar.setBorder(bordeRelieveRosa);
        btnMinimizar.addActionListener(e -> jfrPrincipal.setState(Frame.ICONIFIED));
        pnlIzquierda.add(btnMinimizar);
        pnlBarraTitulo.add(pnlIzquierda, BorderLayout.WEST);

        // Texto Central (en blanco como en la captura)
        JLabel lblTitulo = new JLabel("Chat Room", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 12));
        lblTitulo.setForeground(Color.WHITE);
        pnlBarraTitulo.add(lblTitulo, BorderLayout.CENTER);

        // Botones Maximizar y Cerrar (Extremo Derecho)
        JPanel pnlDerecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 2, 1));
        pnlDerecha.setOpaque(false);

        JButton btnMaximizar = new JButton("[]");
        btnMaximizar.setFont(new Font("Arial", Font.BOLD, 8));
        btnMaximizar.setPreferredSize(new Dimension(20, 20));
        btnMaximizar.setMargin(new Insets(0, 0, 0, 0));
        btnMaximizar.setFocusPainted(false);
        btnMaximizar.setBackground(colorBordeRosa);
        btnMaximizar.setBorder(bordeRelieveRosa);
        btnMaximizar.addActionListener(e -> {
            if (jfrPrincipal.getExtendedState() == Frame.MAXIMIZED_BOTH) {
                jfrPrincipal.setExtendedState(Frame.NORMAL);
            } else {
                jfrPrincipal.setExtendedState(Frame.MAXIMIZED_BOTH);
            }
        });

        JButton btnCerrar = new JButton("X");
        btnCerrar.setFont(new Font("Arial", Font.BOLD, 9));
        btnCerrar.setPreferredSize(new Dimension(20, 20));
        btnCerrar.setMargin(new Insets(0, 0, 0, 0));
        btnCerrar.setFocusPainted(false);
        btnCerrar.setBackground(colorBordeRosa);
        btnCerrar.setBorder(bordeRelieveRosa);
        btnCerrar.addActionListener(e -> System.exit(0));

        pnlDerecha.add(btnMaximizar);
        pnlDerecha.add(btnCerrar);
        pnlBarraTitulo.add(pnlDerecha, BorderLayout.EAST);

        // 3. PANEL INTERIOR PRINCIPAL (Color Gris Arena)
        JPanel pnlGrisInterior = new JPanel(new BorderLayout(0, 8));
        pnlGrisInterior.setBackground(colorFondoGrisPrincipal);
        pnlGrisInterior.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 1),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)
        ));

        // ZONA SUPERIOR: Área de Chat + Botones Laterales
        JPanel pnlZonaSuperior = new JPanel(new BorderLayout(8, 0));
        pnlZonaSuperior.setOpaque(false);

        // Historial del chat (Área grande izquierda)
        JTextArea txtHistorialChat = new JTextArea();
        txtHistorialChat.setBackground(colorCajasTexto);
        txtHistorialChat.setEditable(false);
        txtHistorialChat.setBorder(BorderFactory.createLoweredBevelBorder());
        pnlZonaSuperior.add(txtHistorialChat, BorderLayout.CENTER);

        // Panel de Botones laterales (Derecha)
        JPanel pnlBotonesEste = new JPanel(new GridLayout(2, 1, 0, 6));
        pnlBotonesEste.setOpaque(false);

        JPanel pnlContenedorBotones = new JPanel(new BorderLayout());
        pnlContenedorBotones.setOpaque(false);

        Font fuenteBotones = new Font("Dialog", Font.PLAIN, 12);

        JButton btnSend = new JButton("Send");
        btnSend.setFont(fuenteBotones);
        btnSend.setBackground(colorBotonGris);
        btnSend.setFocusPainted(false);
        btnSend.setBorder(BorderFactory.createRaisedBevelBorder());
        btnSend.setPreferredSize(new Dimension(55, 24));

        JButton btnQuit = new JButton("Quit");
        btnQuit.setFont(fuenteBotones);
        btnQuit.setBackground(colorBotonGris);
        btnQuit.setFocusPainted(false);
        btnQuit.setBorder(BorderFactory.createRaisedBevelBorder());

        pnlBotonesEste.add(btnSend);
        pnlBotonesEste.add(btnQuit);
        pnlContenedorBotones.add(pnlBotonesEste, BorderLayout.NORTH);
        
        pnlZonaSuperior.add(pnlContenedorBotones, BorderLayout.EAST);

        // ====================================================
        // ZONA INFERIOR: Campo de entrada extendido a lo ancho
        // ====================================================
        JTextField txtMensajeEntrada = new JTextField();
        txtMensajeEntrada.setBackground(colorCajasTexto);
        txtMensajeEntrada.setBorder(BorderFactory.createLoweredBevelBorder());
        txtMensajeEntrada.setPreferredSize(new Dimension(0, 24));

        // Ensamblado en el panel gris central
        pnlGrisInterior.add(pnlZonaSuperior, BorderLayout.CENTER);
        pnlGrisInterior.add(txtMensajeEntrada, BorderLayout.SOUTH);

        // Ensamblado final de componentes dentro de jpnPrincipal
        jpnPrincipal.add(pnlBarraTitulo, BorderLayout.NORTH);
        jpnPrincipal.add(pnlGrisInterior, BorderLayout.CENTER);

        // Añadir jpnPrincipal a jfrPrincipal
        jfrPrincipal.add(jpnPrincipal);
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new Ejercicio8ChatRoom().setVisible(true);
        });
    }
}

