package tema7.practica08;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/** Práctica 08: juego de mecanografía, con la ampliación del ranking en fichero. */
public class Mecanografia extends JFrame {

    private static final int NUM_LETRAS = 20;
    private static final Path RANKING = Path.of("src/tema7/ejemplos/ranking.csv");

    record Puntuacion(String nombre, int aciertos, double segundos) { }

    private final JLabel letra = new JLabel("-", SwingConstants.CENTER);
    private final JLabel info = new JLabel("Pulsa Iniciar", SwingConstants.CENTER);
    private final JPanel panel = new JPanel(new BorderLayout());
    private final Random azar = new Random();

    private boolean jugando = false;
    private int mostradas, aciertos;
    private long inicio;

    public Mecanografia() {
        super("Mecanografía");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        letra.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 96));

        panel.add(letra, BorderLayout.CENTER);
        panel.add(info, BorderLayout.SOUTH);
        panel.setFocusable(true);               // sin foco no llegan las teclas
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) { comprobar(e.getKeyChar()); }
        });

        JButton iniciar = new JButton("Iniciar / Reiniciar");
        iniciar.addActionListener(e -> iniciar());

        add(panel, BorderLayout.CENTER);
        add(iniciar, BorderLayout.SOUTH);
        setSize(340, 300);
        setLocationRelativeTo(null);
    }

    private void iniciar() {
        mostradas = 0;
        aciertos = 0;
        jugando = true;
        inicio = System.nanoTime();
        siguienteLetra();
        panel.requestFocusInWindow();           // el foco lo tenía el botón
    }

    private void siguienteLetra() {
        letra.setText(String.valueOf((char) ('A' + azar.nextInt(26))));
        mostradas++;
        info.setText("Letra " + mostradas + " de " + NUM_LETRAS + "  |  Aciertos: " + aciertos);
    }

    private void comprobar(char tecla) {
        if (!jugando) return;
        if (Character.toUpperCase(tecla) == letra.getText().charAt(0)) aciertos++;
        if (mostradas < NUM_LETRAS) siguienteLetra();       // acierte o falle
        else terminar();
    }

    private void terminar() {
        jugando = false;
        double segundos = (System.nanoTime() - inicio) / 1e9;
        letra.setText("-");
        info.setText(String.format("Aciertos: %d de %d en %.2f s", aciertos, NUM_LETRAS, segundos));

        String nombre = JOptionPane.showInputDialog(this, info.getText() + "\nEscribe tu nombre:");
        if (nombre == null || nombre.isBlank()) return;     // no quiere guardar
        try {
            guardar(new Puntuacion(nombre.trim().replace(';', ' '), aciertos, segundos));
            int r = JOptionPane.showConfirmDialog(this, "¿Quieres ver las 10 mejores puntuaciones?",
                    "Ranking", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) mostrarRanking();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error con el ranking: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    static void guardar(Puntuacion p) throws IOException {
        Files.writeString(RANKING,
                p.nombre() + ";" + p.aciertos() + ";" + p.segundos() + System.lineSeparator(),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    static List<Puntuacion> mejores(int n) throws IOException {
        List<Puntuacion> lista = new ArrayList<>();
        for (String linea : Files.readAllLines(RANKING)) {
            String[] c = linea.split(";");
            lista.add(new Puntuacion(c[0], Integer.parseInt(c[1]), Double.parseDouble(c[2])));
        }
        // Más aciertos primero; con los mismos aciertos, menos tiempo
        lista.sort(Comparator.comparingInt(Puntuacion::aciertos).reversed()
                             .thenComparingDouble(Puntuacion::segundos));
        return lista.subList(0, Math.min(n, lista.size()));
    }

    private void mostrarRanking() throws IOException {
        StringBuilder sb = new StringBuilder();
        int puesto = 1;
        for (Puntuacion p : mejores(10))
            sb.append(String.format("%d. %s: %d aciertos, %.2f s%n",
                    puesto++, p.nombre(), p.aciertos(), p.segundos()));
        JOptionPane.showMessageDialog(this, sb.toString(), "Mejores puntuaciones",
                JOptionPane.PLAIN_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Mecanografia().setVisible(true));
    }
}
