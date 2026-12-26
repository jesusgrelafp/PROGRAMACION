package tema7.practica09.tresenraya;

/** Modelo: reglas del tres en raya. No sabe nada de la interfaz. */
public class Tablero {

    private static final int[][] LINEAS = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, {0, 4, 8}, {2, 4, 6}
    };

    private final char[] casillas = new char[9];
    private char turno;
    private int jugadas;

    public Tablero() { reiniciar(); }

    public void reiniciar() {
        java.util.Arrays.fill(casillas, ' ');
        turno = 'X';
        jugadas = 0;
    }

    public char getTurno() { return turno; }

    /** Coloca la ficha del turno actual. Devuelve false si la jugada no es posible. */
    public boolean jugar(int pos) {
        if (casillas[pos] != ' ' || haTerminado()) return false;
        casillas[pos] = turno;
        jugadas++;
        turno = turno == 'X' ? 'O' : 'X';
        return true;
    }

    /** Devuelve 'X', 'O' o un espacio si todavía no hay ganador. */
    public char getGanador() {
        for (int[] l : LINEAS)
            if (casillas[l[0]] != ' ' && casillas[l[0]] == casillas[l[1]]
                    && casillas[l[1]] == casillas[l[2]]) return casillas[l[0]];
        return ' ';
    }

    public boolean haTerminado() { return jugadas == 9 || getGanador() != ' '; }
}
