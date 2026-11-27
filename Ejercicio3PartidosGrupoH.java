package paquete;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Ejercicio3PartidosGrupoH extends JFrame {
    private JFrame jfrPrincipal;
    private JPanel jpnPrincipal;

    public Ejercicio3PartidosGrupoH() {
        jfrPrincipal = this;
        jfrPrincipal.setTitle("JFrame");
        jfrPrincipal.setSize(320, 460);
        jfrPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jfrPrincipal.setLocationRelativeTo(null);

        jpnPrincipal = new JPanel(new BorderLayout(0, 10));
        jpnPrincipal.setBackground(Color.WHITE);
        jpnPrincipal.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        // 1. TÍTULO SUPERIOR ("GRUPO H")
        JPanel pnlTitulo = new JPanel(new GridLayout());
        pnlTitulo.setBackground(Color.RED);
        pnlTitulo.setPreferredSize(new Dimension(280, 48));

        JLabel lblTitulo = new JLabel("GRUPO H", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.PLAIN, 26));
        lblTitulo.setForeground(new Color(40, 40, 40));
        pnlTitulo.add(lblTitulo);

        jpnPrincipal.add(pnlTitulo, BorderLayout.NORTH);

        // Contenedor principal para la lista de partidos
        JPanel pnlPartidos = new JPanel();
        pnlPartidos.setLayout(new BoxLayout(pnlPartidos, BoxLayout.Y_AXIS));
        pnlPartidos.setBackground(Color.WHITE);

        // 2. AGREGAR LOS 4 PARTIDOS (Pasando el nombre del archivo de imagen)
        pnlPartidos.add(crearFilaPartido("miércoles, 16 de jun 5:30h", "Nelspruit", "hn.png", "0", "1", "cl.png", true));
        pnlPartidos.add(crearFilaPartido("miércoles, 16 de jun 11:00h", "Durban", "es.png", "0", "1", "ch.png", true));
        pnlPartidos.add(crearFilaPartido("lunes, 21 de jun 11:00h", "Bahía Nelson", "cl.png", "1", "0", "ch.png", true));
        pnlPartidos.add(crearFilaPartido("lunes, 21 de jun 15:30h", "Johannesburgo", "es.png", "2", "0", "hn.png", true));

        jpnPrincipal.add(pnlPartidos, BorderLayout.CENTER);
        jfrPrincipal.add(jpnPrincipal);
    }

    private JPanel crearFilaPartido(String fecha, String sede, String imgBandera1, String g1, String g2, String imgBandera2, boolean mostrarLinea) {
        JPanel pnlBloque = new JPanel(new BorderLayout(0, 4));
        pnlBloque.setBackground(Color.WHITE);
        pnlBloque.setBorder(BorderFactory.createEmptyBorder(4, 0, 8, 0));

        JPanel pnlSuperior = new JPanel(new BorderLayout());
        pnlSuperior.setBackground(Color.WHITE);

        JPanel pnlTextos = new JPanel(new BorderLayout());
        pnlTextos.setBackground(Color.WHITE);
        pnlTextos.setBorder(BorderFactory.createEmptyBorder(0, 0, 2, 0));

        JLabel lblFecha = new JLabel(fecha);
        lblFecha.setFont(new Font("Arial", Font.BOLD, 10));
        lblFecha.setForeground(Color.BLACK);

        JLabel lblSede = new JLabel(sede);
        lblSede.setFont(new Font("Arial", Font.BOLD, 10));
        lblSede.setForeground(Color.BLACK);

        pnlTextos.add(lblFecha, BorderLayout.WEST);
        pnlTextos.add(lblSede, BorderLayout.EAST);
        pnlSuperior.add(pnlTextos, BorderLayout.CENTER);

        if (mostrarLinea) {
            JSeparator separador = new JSeparator();
            separador.setForeground(Color.GRAY);
            pnlSuperior.add(separador, BorderLayout.SOUTH);
        }

        pnlBloque.add(pnlSuperior, BorderLayout.NORTH);

        JPanel pnlMarcador = new JPanel();
        pnlMarcador.setLayout(new BoxLayout(pnlMarcador, BoxLayout.X_AXIS));
        pnlMarcador.setBackground(Color.WHITE);

        // Cargar imágenes en JLabels redimensionadas a 48x32
        JLabel bandera1 = crearEtiquetaBandera(imgBandera1);
        JTextField txtG1 = crearCajaGoles(g1);

        JLabel lblVS = new JLabel("VS", SwingConstants.CENTER);
        lblVS.setFont(new Font("Serif", Font.BOLD, 20));
        lblVS.setForeground(Color.BLACK);
        lblVS.setPreferredSize(new Dimension(38, 32));
        lblVS.setMaximumSize(new Dimension(38, 32));

        JTextField txtG2 = crearCajaGoles(g2);
        JLabel bandera2 = crearEtiquetaBandera(imgBandera2);

        pnlMarcador.add(bandera1);
        pnlMarcador.add(Box.createHorizontalGlue());
        pnlMarcador.add(txtG1);
        pnlMarcador.add(Box.createHorizontalStrut(4));
        pnlMarcador.add(lblVS);
        pnlMarcador.add(Box.createHorizontalStrut(4));
        pnlMarcador.add(txtG2);
        pnlMarcador.add(Box.createHorizontalGlue());
        pnlMarcador.add(bandera2);

        pnlBloque.add(pnlMarcador, BorderLayout.CENTER);
        return pnlBloque;
    }

    // Nuevo método para cargar y ajustar la imagen desde archivo
    private JLabel crearEtiquetaBandera(String nombreArchivo) {
        JLabel lblBandera = new JLabel();
        Dimension tamano = new Dimension(48, 32);
        lblBandera.setPreferredSize(tamano);
        lblBandera.setMaximumSize(tamano);
        lblBandera.setMinimumSize(tamano);
        lblBandera.setHorizontalAlignment(SwingConstants.CENTER);

        // Ruta donde buscará las imágenes (carpeta "imagenes" en la raíz del proyecto)
        java.net.URL urlImagen = getClass().getResource("/imagenes/" + nombreArchivo);

        if (urlImagen != null) {
            ImageIcon iconoOriginal = new ImageIcon(urlImagen);
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(48, 32, Image.SCALE_SMOOTH);
            lblBandera.setIcon(new ImageIcon(imagenEscalada));
        } else {
            lblBandera.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
            lblBandera.setText(nombreArchivo.replace(".png", "").toUpperCase());
            lblBandera.setFont(new Font("Arial", Font.PLAIN, 10));
        }

        return lblBandera;
    }

    private JTextField crearCajaGoles(String goles) {
        JTextField txtGoles = new JTextField(goles);
        txtGoles.setHorizontalAlignment(JTextField.CENTER);
        txtGoles.setFont(new Font("Arial", Font.PLAIN, 24));
        txtGoles.setForeground(Color.BLACK);
        txtGoles.setEditable(false);
        txtGoles.setBackground(Color.WHITE);
        txtGoles.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        txtGoles.setPreferredSize(new Dimension(48, 34));
        txtGoles.setMaximumSize(new Dimension(48, 34));
        return txtGoles;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Ejercicio3PartidosGrupoH().setVisible(true));
    }
}
