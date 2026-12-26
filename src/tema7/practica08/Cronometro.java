package tema7.practica08;

import javax.swing.*;
import java.awt.*;

/** Práctica 08: cronómetro con segundos y centésimas. */
public class Cronometro extends JFrame {

    private final JLabel pantalla = new JLabel("0:00", SwingConstants.CENTER);
    private final JButton iniciar = new JButton("Iniciar");
    private final Timer reloj = new Timer(10, e -> actualizar());

    // El Timer solo refresca la pantalla. El tiempo se mide con el reloj del sistema,
    // porque el Timer no garantiza que cada aviso llegue exactamente a los 10 ms
    private long inicio;                        // instante de la última puesta en marcha
    private long acumulado;                     // nanosegundos de los tramos anteriores

    public Cronometro() {
        super("Cronómetro");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        pantalla.setFont(new Font(Font.MONOSPACED, Font.BOLD, 48));
        iniciar.addActionListener(e -> iniciarOPausar());
        JButton reiniciar = new JButton("Reiniciar");
        reiniciar.addActionListener(e -> reiniciar());

        JPanel botones = new JPanel();
        botones.add(iniciar);
        botones.add(reiniciar);

        add(pantalla, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        setSize(320, 180);
        setLocationRelativeTo(null);
    }

    private long transcurrido() {
        return acumulado + (reloj.isRunning() ? System.nanoTime() - inicio : 0);
    }

    private void iniciarOPausar() {
        if (reloj.isRunning()) {
            acumulado = transcurrido();         // antes de parar el reloj
            reloj.stop();
            iniciar.setText("Continuar");
        } else {
            inicio = System.nanoTime();
            reloj.start();
            iniciar.setText("Pausar");
        }
        actualizar();
    }

    private void reiniciar() {
        reloj.stop();
        acumulado = 0;
        iniciar.setText("Iniciar");
        actualizar();
    }

    static String formatear(long nanos) {
        long centesimas = nanos / 10_000_000;
        return String.format("%d:%02d", centesimas / 100, centesimas % 100);
    }

    private void actualizar() {
        pantalla.setText(formatear(transcurrido()));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Cronometro().setVisible(true));
    }
}
