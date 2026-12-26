package tema7.practica07;

import javax.swing.*;
import java.awt.*;

/** Práctica 07.1: calculadora con desplegable de operaciones. */
public class Calculadora extends JFrame {

    private final JTextField campoA = new JTextField(8);
    private final JTextField campoB = new JTextField(8);
    private final JComboBox<String> operacion = new JComboBox<>(new String[] {"+", "-", "×", "÷"});
    private final JLabel resultado = new JLabel("Introduce dos números");

    public Calculadora() {
        super("Calculadora");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JButton calcular = new JButton("Calcular");
        calcular.addActionListener(e -> mostrarResultado());

        JPanel datos = new JPanel();
        datos.add(campoA);
        datos.add(operacion);
        datos.add(campoB);
        datos.add(calcular);

        JPanel abajo = new JPanel();
        abajo.add(resultado);

        add(datos, BorderLayout.CENTER);
        add(abajo, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(calcular);       // Intro equivale a pulsar el botón
        pack();
        setLocationRelativeTo(null);
    }

    private void mostrarResultado() {
        try {
            double a = leer(campoA), b = leer(campoB);
            resultado.setText("Resultado: " + calcular(a, b, (String) operacion.getSelectedItem()));
        } catch (NumberFormatException ex) {
            resultado.setText("Error: escribe solo números");
        } catch (ArithmeticException ex) {
            resultado.setText("Error: " + ex.getMessage());
        }
    }

    private static double leer(JTextField campo) {
        return Double.parseDouble(campo.getText().trim().replace(',', '.'));
    }

    /** Lógica separada de la interfaz: se puede probar sin abrir la ventana. */
    static double calcular(double a, double b, String op) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "×" -> a * b;
            case "÷" -> {
                // Con double, dividir entre 0 no lanza excepción: devuelve Infinity
                if (b == 0) throw new ArithmeticException("no se puede dividir entre cero");
                yield a / b;
            }
            default -> throw new IllegalArgumentException("Operación desconocida: " + op);
        };
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculadora().setVisible(true));
    }
}
