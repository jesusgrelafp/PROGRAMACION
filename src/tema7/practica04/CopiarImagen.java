package tema7.practica04;

import java.io.*;

/** Práctica 04.3: copia una imagen con buffer y sin buffer. */
public class CopiarImagen {

    public static void copiarSinBuffer(String origen, String destino) throws IOException {
        try (InputStream in = new FileInputStream(origen);
             OutputStream out = new FileOutputStream(destino)) {
            copiar(in, out);
        }
    }

    public static void copiarConBuffer(String origen, String destino) throws IOException {
        try (InputStream in = new BufferedInputStream(new FileInputStream(origen));
             OutputStream out = new BufferedOutputStream(new FileOutputStream(destino))) {
            copiar(in, out);
        }
    }

    /** Polimorfismo: el mismo código sirve para cualquier flujo de bytes. */
    private static void copiar(InputStream in, OutputStream out) throws IOException {
        int b;
        while ((b = in.read()) != -1) out.write(b);
    }

    public static void main(String[] args) {
        String origen = "src/tema7/ejemplos/imagen.jpg";
        try {
            long inicio = System.nanoTime();
            copiarSinBuffer(origen, "src/tema7/ejemplos/copia1.jpg");
            System.out.printf("Sin buffer: %.2f ms%n", (System.nanoTime() - inicio) / 1e6);

            inicio = System.nanoTime();
            copiarConBuffer(origen, "src/tema7/ejemplos/copia2.jpg");
            System.out.printf("Con buffer: %.2f ms%n", (System.nanoTime() - inicio) / 1e6);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
