package tema7.practica07;

import javax.swing.*;
import java.io.IOException;
import java.nio.file.*;

/**
 * Práctica 07.5: ficha de alumno diseñada con Swing UI Designer.
 *
 * El diseño está en FichaAlumno.form. Aquí no se crea ningún componente ni se usa
 * setLayout(): IntelliJ genera ese código al compilar, a partir del formulario.
 * El nombre de cada atributo coincide con el «field name» del componente.
 */
public class FichaAlumno {

    private static final Path FICHERO = Path.of("src/tema7/ejemplos/fichas.csv");

    private JPanel panelPrincipal;
    private JTextField campoNombre;
    private JComboBox<String> comboCiclo;
    private JRadioButton radioPrimero;
    private JRadioButton radioSegundo;
    private JCheckBox checkRepite;
    private JButton botonGuardar;
    private JButton botonLimpiar;
    private JLabel etiquetaEstado;

    public FichaAlumno() {
        // Al llegar aquí los componentes ya están creados
        botonGuardar.addActionListener(e -> guardar());
        botonLimpiar.addActionListener(e -> limpiar());
    }

    private void guardar() {
        String nombre = campoNombre.getText().trim();
        if (nombre.isEmpty()) {
            etiquetaEstado.setText("El nombre es obligatorio");
            return;
        }
        String linea = crearLinea(nombre, (String) comboCiclo.getSelectedItem(),
                radioPrimero.isSelected() ? 1 : 2, checkRepite.isSelected());
        try {
            Files.writeString(FICHERO, linea + System.lineSeparator(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            limpiar();
            etiquetaEstado.setText("Guardado: " + nombre);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(panelPrincipal, "No se pudo guardar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** El punto y coma es el separador: no puede formar parte del nombre. */
    static String crearLinea(String nombre, String ciclo, int curso, boolean repite) {
        return nombre.replace(';', ' ') + ";" + ciclo + ";" + curso + ";" + (repite ? "sí" : "no");
    }

    private void limpiar() {
        campoNombre.setText("");
        comboCiclo.setSelectedIndex(0);
        radioPrimero.setSelected(true);         // el ButtonGroup desmarca el otro
        checkRepite.setSelected(false);
        etiquetaEstado.setText("Rellena la ficha");
        campoNombre.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Ficha de alumno");
            ventana.setContentPane(new FichaAlumno().panelPrincipal);
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
