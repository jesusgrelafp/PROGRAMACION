package tema7.practica07;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.file.*;
import java.util.Arrays;

/**
 * Prácticas 07.3 y 07.4: registro de usuarios con validación.
 * En el fichero solo se guarda el nombre de usuario. Una contraseña nunca debe
 * guardarse en claro.
 */
public class Registro extends JFrame {

    private static final Path FICHERO = Path.of("src/tema7/ejemplos/usuarios.txt");

    private final JTextField usuario = new JTextField(15);
    private final JPasswordField clave = new JPasswordField(15);
    private final JPasswordField repetir = new JPasswordField(15);

    public Registro() {
        super("Registro de usuarios");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel campos = new JPanel(new GridLayout(3, 2, 8, 8));
        campos.setBorder(BorderFactory.createEmptyBorder(12, 12, 4, 12));
        campos.add(new JLabel("Usuario:"));
        campos.add(usuario);
        campos.add(new JLabel("Contraseña:"));
        campos.add(clave);
        campos.add(new JLabel("Repite la contraseña:"));
        campos.add(repetir);

        JButton registrar = new JButton("Registrar");
        registrar.addActionListener(e -> registrar());
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(registrar);

        add(campos, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(null);
    }

    /** Devuelve el mensaje de error, o null si los datos son correctos. */
    static String validar(String usuario, char[] clave, char[] repetida) {
        String c = new String(clave);
        if (usuario.isBlank()) return "El usuario es obligatorio";
        if (c.length() < 8) return "La contraseña debe tener al menos 8 caracteres";
        if (!c.matches(".*\\p{Lu}.*")) return "Falta una mayúscula en la contraseña";
        if (!c.matches(".*\\p{Ll}.*")) return "Falta una minúscula en la contraseña";
        if (!c.matches(".*\\d.*")) return "Falta un número en la contraseña";
        if (!Arrays.equals(clave, repetida)) return "Las contraseñas no coinciden";
        return null;
    }

    static boolean existe(String usuario) throws IOException {
        if (Files.notExists(FICHERO)) return false;
        for (String u : Files.readAllLines(FICHERO))
            if (u.equalsIgnoreCase(usuario)) return true;
        return false;
    }

    private void registrar() {
        String nombre = usuario.getText().trim();
        String error = validar(nombre, clave.getPassword(), repetir.getPassword());
        try {
            if (error == null && existe(nombre)) error = "Ese usuario ya existe";
            if (error != null) {
                JOptionPane.showMessageDialog(this, error, "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Files.writeString(FICHERO, nombre + System.lineSeparator(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            JOptionPane.showMessageDialog(this, "Usuario registrado correctamente");
            usuario.setText("");
            clave.setText("");
            repetir.setText("");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Registro().setVisible(true));
    }
}
