package tema4.practica13;

import tema4.practica10.Punto;

public class AppGraficoPuntos {
    public static void main(String[] args) {
        GraficoPuntos grafico = new GraficoPuntos();

        grafico.anadirPunto(new Punto(2, 3));
        grafico.anadirPunto(new Punto(5, 1));
        grafico.anadirPunto(new Punto(2, 3));  // repetido: no se añade
        grafico.anadirPunto(new Punto(-1, 4)); // coordenada negativa: no se añade

        System.out.println("\nPuntos del gráfico:");
        grafico.mostrarPuntos();

        grafico.eliminarUltimoPunto();

        System.out.println("\nPuntos tras eliminar el último:");
        grafico.mostrarPuntos();
    }
}
