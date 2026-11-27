package paquete;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Ejercicio4TutorialdeJavaAWT extends JFrame {

    // Declaración de los componentes principales sugeridos
    private JFrame jfrPrincipal;
    private JPanel jpnPrincipal;

    private JPanel pnlCuadricula;
    private JButton[] botones;
    
    // Variables para gestionar el movimiento de la ventana
    private int mouseX;
    private int mouseY;

    public Ejercicio4TutorialdeJavaAWT() {
        // Asignamos la referencia de esta misma ventana a jfrPrincipal
        jfrPrincipal = this;

        jfrPrincipal.setUndecorated(true);
        jfrPrincipal.setSize(320, 200);
        jfrPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrPrincipal.setLocationRelativeTo(null);
        
        // Colores idénticos a la imagen original
        Color colorRosa = new Color(204, 114, 131);
        Color colorRosaClaro = new Color(235, 165, 180);
        Color colorRosaOscuro = new Color(130, 65, 78);
        Color colorGrisFondo = new Color(204, 204, 204);
        Color colorBotonGris = new Color(220, 220, 220);

        // Borde en relieve rosa para el marco y los botones de ventana
        Border bordeRelieveRosa = BorderFactory.createBevelBorder(
                BevelBorder.RAISED, colorRosaClaro, colorRosaOscuro
        );

        // Inicializar el panel principal con BorderLayout y marco exterior rosa completo
        jpnPrincipal = new JPanel(new BorderLayout());
        jpnPrincipal.setBackground(colorRosa);
        jpnPrincipal.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.BLACK, 1),
                BorderFactory.createCompoundBorder(
                        bordeRelieveRosa,
                        BorderFactory.createEmptyBorder(3, 3, 3, 3)
                )
        ));

        // 2. Barra de Título (Sección Superior)
        JPanel pnlBarraTitulo = new JPanel(new BorderLayout());
        pnlBarraTitulo.setBackground(colorRosa);
        pnlBarraTitulo.setPreferredSize(new Dimension(320, 26));
        pnlBarraTitulo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 1),
                bordeRelieveRosa
        ));
        
        // Eventos para poder mover la ventana al arrastrar la barra rosa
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

        // --- EXTREMO IZQUIERDO: Botón de Minimizar ---
        JPanel pnlIzquierda = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 1));
        pnlIzquierda.setOpaque(false);
        JButton btnMinimizar = new JButton("_");
        btnMinimizar.setFont(new Font("Arial", Font.BOLD, 9));
        btnMinimizar.setPreferredSize(new Dimension(20, 20));
        btnMinimizar.setMargin(new Insets(0, 0, 0, 0));
        btnMinimizar.setFocusPainted(false);
        btnMinimizar.setBackground(colorRosa);
        btnMinimizar.setBorder(bordeRelieveRosa);
        // Funcionalidad Minimizar utilizando jfrPrincipal
        btnMinimizar.addActionListener(e -> jfrPrincipal.setState(Frame.ICONIFIED));
        pnlIzquierda.add(btnMinimizar);
        pnlBarraTitulo.add(pnlIzquierda, BorderLayout.WEST);

        // --- CENTRO: Texto del Título ---
        JLabel lblTitulo = new JLabel("Tutorial de Java, AWT", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 12));
        lblTitulo.setForeground(Color.BLACK);
        pnlBarraTitulo.add(lblTitulo, BorderLayout.CENTER);

        // --- EXTREMO DERECHO: Botones Maximizar y Cerrar ---
        JPanel pnlDerecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 2, 1));
        pnlDerecha.setOpaque(false);
        
        JButton btnMaximizar = new JButton("[]");
        btnMaximizar.setFont(new Font("Arial", Font.BOLD, 8));
        btnMaximizar.setPreferredSize(new Dimension(20, 20));
        btnMaximizar.setMargin(new Insets(0, 0, 0, 0));
        btnMaximizar.setFocusPainted(false);
        btnMaximizar.setBackground(colorRosa);
        btnMaximizar.setBorder(bordeRelieveRosa);
        // Funcionalidad Maximizar/Restaurar utilizando jfrPrincipal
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
        btnCerrar.setBackground(colorRosa);
        btnCerrar.setBorder(bordeRelieveRosa);
        btnCerrar.addActionListener(e -> System.exit(0));

        pnlDerecha.add(btnMaximizar);
        pnlDerecha.add(btnCerrar);
        pnlBarraTitulo.add(pnlDerecha, BorderLayout.EAST);

        // 3. Contenedor Principal Central Gris
        JPanel pnlContenedorPrincipal = new JPanel(new BorderLayout());
        pnlContenedorPrincipal.setBackground(colorGrisFondo);
        pnlContenedorPrincipal.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 1));

        Font fuenteItalic = new Font("Serif", Font.BOLD | Font.ITALIC, 13);

        // 4. Panel de la cuadrícula de botones superior
        pnlCuadricula = new JPanel(new GridLayout(2, 3, 2, 2));
        pnlCuadricula.setBackground(colorGrisFondo);
        pnlCuadricula.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));

        botones = new JButton[6];
        for (int i = 0; i < 6; i++) {
            botones[i] = new JButton("Boton" + i);
            botones[i].setFont(fuenteItalic);
            botones[i].setFocusPainted(false);
            botones[i].setBackground(colorBotonGris);
            botones[i].setBorder(BorderFactory.createRaisedBevelBorder());
            pnlCuadricula.add(botones[i]);
        }

        // 5. Panel Inferior (Controles de tamaño)
        JPanel pnlControles = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 14));
        pnlControles.setBackground(colorGrisFondo);

        JButton btn3x2 = new JButton("3x2");
        btn3x2.setFont(fuenteItalic);
        btn3x2.setBackground(colorBotonGris);
        btn3x2.setBorder(BorderFactory.createRaisedBevelBorder());
        btn3x2.setFocusPainted(false);
        
        JButton btn2x3 = new JButton("2x3");
        btn2x3.setFont(fuenteItalic);
        btn2x3.setBackground(colorBotonGris);
        btn2x3.setBorder(BorderFactory.createRaisedBevelBorder());
        btn2x3.setFocusPainted(false);

        btn3x2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reasignarCuadrada(3, 2);
            }
        });

        btn2x3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                reasignarCuadrada(2, 3);
            }
        });

        pnlControles.add(btn3x2);
        pnlControles.add(btn2x3);

        // Ensamblado del panel central
        pnlContenedorPrincipal.add(pnlCuadricula, BorderLayout.NORTH);
        pnlContenedorPrincipal.add(pnlControles, BorderLayout.SOUTH);

        // Unión final de componentes dentro de jpnPrincipal
        jpnPrincipal.add(pnlBarraTitulo, BorderLayout.NORTH);
        jpnPrincipal.add(pnlContenedorPrincipal, BorderLayout.CENTER);

        // Añadir jpnPrincipal a jfrPrincipal
        jfrPrincipal.add(jpnPrincipal);
    }

    private void reasignarCuadrada(int filas, int columnas) {
        pnlCuadricula.setLayout(new GridLayout(filas, columnas, 2, 2));
        for (JButton btn : botones) {
            btn.setBorder(BorderFactory.createRaisedBevelBorder());
        }
        pnlCuadricula.revalidate();
        pnlCuadricula.repaint();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            new Ejercicio4TutorialdeJavaAWT().setVisible(true);
        });
    }
}
