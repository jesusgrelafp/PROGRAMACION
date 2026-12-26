package tema7.practica07;

import javax.swing.*;
import java.awt.*;

/** Práctica 07.2: conversor de euros a dólares y viceversa. */
public class Conversor extends JFrame {

    private static final double EUROS_POR_DOLAR = 0.91;     // valor de ejemplo del enunciado

    private final JTextField cantidad = new JTextField(10);
    private final JLabel resultado = new JLabel("Introduce una cantidad");

    public Conversor() {
        super("Conversor de moneda");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton aDolares = new JButton("€ → $");
        JButton aEuros = new JButton("$ → €");
        // Un mismo método para los dos botones: solo cambia el parámetro
        aDolares.addActionListener(e -> convertir(true));
        aEuros.addActionListener(e -> convertir(false));

        add(cantidad);
        add(aDolares);
        add(aEuros);
        add(resultado);
        setSize(360, 110);
        setLocationRelativeTo(null);
    }

    static double aDolares(double euros) { return euros / EUROS_POR_DOLAR; }
    static double aEuros(double dolares) { return dolares * EUROS_POR_DOLAR; }

    private void convertir(boolean deEurosADolares) {
        try {
            double n = Double.parseDouble(cantidad.getText().trim().replace(',', '.'));
            resultado.setText(deEurosADolares
                    ? String.format("%.2f € = %.2f $", n, aDolares(n))
                    : String.format("%.2f $ = %.2f €", n, aEuros(n)));
        } catch (NumberFormatException ex) {
            resultado.setText("Error: escribe un número");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Conversor().setVisible(true));
    }
}
