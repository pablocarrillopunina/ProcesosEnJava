package varioscomandos;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Clase que ejecuta un comando de sistema para obtener y mostrar la fecha actual.
 * El comando se ajusta automáticamente para funcionar en Windows y Linux.
 */
public class FechaHoy {

    /**
     * Método principal que ejecuta el comando de fecha y muestra el resultado.
     * <p>
     * - En Windows, ejecuta: {@code cmd.exe /c date /T}. El modificador {@code /T} hace que solo
     *   muestre la fecha sin pedir una nueva.
     * - En Linux, ejecuta: {@code date}.
     * <p>
     * El programa muestra la salida estándar y los errores por separado, y finaliza
     * indicando el código de salida del proceso.
     * 
     * @param args Argumentos de la línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {
        Process proceso = null;

        try {
            ProcessBuilder pb;

            // Detección del sistema operativo para construir el comando adecuado.
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                // Comando para Windows: 'date /T' solo muestra la fecha.
                pb = new ProcessBuilder("cmd.exe", "/c", "date", "/T");
            } else {
                // Comando estándar para Linux/Unix.
                pb = new ProcessBuilder("date");
            }

            // Inicia el proceso.
            proceso = pb.start();
            
            // Muestra la salida estándar del comando (la fecha).
            System.out.println("--- FECHA ACTUAL ---");
            imprimir(proceso.getInputStream());

            // Muestra posibles errores que hayan ocurrido.
            System.out.println("\n--- ERRORES (si los hay) ---");
            imprimir(proceso.getErrorStream());

            // Espera a que el proceso termine y obtiene su código de salida.
            int exitCode = proceso.waitFor();
            System.out.println("\nCódigo de salida: " + exitCode);

        } catch (IOException e) {
            System.err.println("No se pudo ejecutar el comando: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("El proceso fue interrumpido: " + e.getMessage());
            Thread.currentThread().interrupt(); // Restablecer el estado de interrupción.
        }
    }

    /**
     * Lee un flujo de entrada (InputStream) y lo imprime línea por línea en la consola.
     *
     * @param stream El InputStream que se va a leer (puede ser de salida o de error).
     * @throws IOException Si ocurre un error durante la lectura.
     */
    private static void imprimir(java.io.InputStream stream) throws IOException {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(stream))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        }
    }
}