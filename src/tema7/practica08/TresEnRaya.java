package tema7.practica08;

import javax.swing.*;
import java.awt.*;

/** Práctica 08: tres en raya para dos jugadores. */
public class TresEnRaya extends JFrame {

    private static final int[][] LINEAS = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8},        // filas
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8},        // columnas
        {0, 4, 8}, {2, 4, 6}                    // diagonales
    };

    private final JButton[] botones = new JButton[9];
    private final int[] tablero = new int[9];   // 0 libre, 1 azul, 2 rojo
    private int turno = 1;
    private int jugadas = 0;

    public TresEnRaya() {
        super("Tres en raya - Turno: azul");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 3, 5, 5));

        for (int i = 0; i < 9; i++) {
            int pos = i;                        // la lambda necesita una variable que no cambie
            botones[i] = new JButton();
            botones[i].setOpaque(true);         // necesario para ver el color en macOS
            botones[i].addActionListener(e -> jugar(pos));
            add(botones[i]);
        }
        reiniciar();
        setSize(320, 340);
        setLocationRelativeTo(null);
    }

    private void jugar(int pos) {
        tablero[pos] = turno;
        jugadas++;
        botones[pos].setBackground(turno == 1 ? Color.BLUE : Color.RED);
        botones[pos].setEnabled(false);

        if (hayGanador(tablero, turno)) terminar("Ha ganado el jugador " + nombre(turno));
        else if (jugadas == 9) terminar("Empate");
        else cambiarTurno();
    }

    static boolean hayGanador(int[] t, int jugador) {
        for (int[] l : LINEAS)
            if (t[l[0]] == jugador && t[l[1]] == jugador && t[l[2]] == jugador) return true;
        return false;
    }

    private void cambiarTurno() {
        turno = turno == 1 ? 2 : 1;
        setTitle("Tres en raya - Turno: " + nombre(turno));
    }

    private static String nombre(int jugador) { return jugador == 1 ? "azul" : "rojo"; }

    private void terminar(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Fin de la partida",
                JOptionPane.INFORMATION_MESSAGE);
        reiniciar();
    }

    private void reiniciar() {
        for (int i = 0; i < 9; i++) {
            tablero[i] = 0;
            botones[i].setBackground(Color.LIGHT_GRAY);
            botones[i].setEnabled(true);
        }
        jugadas = 0;
        turno = 2;
        cambiarTurno();                         // empieza siempre el azul
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TresEnRaya().setVisible(true));
    }
}
