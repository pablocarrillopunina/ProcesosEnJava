package varioscomandos;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/**
 * Clase que ejecuta un comando de sistema para obtener y mostrar información detallada del sistema operativo.
 * El comando se adapta para funcionar en Windows y Linux.
 */
public class InfoSistema {

    /**
     * Método principal que ejecuta el comando de información del sistema y muestra el resultado.
     * <p>
     * - En Windows, ejecuta: {@code cmd.exe /c systeminfo}.
     * - En Linux, ejecuta: {@code uname -a} (muestra toda la información disponible).
     * <p>
     * El programa gestiona la salida del comando y los posibles errores, mostrándolos
     * en la consola. Al finalizar, indica el código de salida del proceso.
     *
     * @param args Argumentos de la línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {
        Process proceso = null;

        try {
            ProcessBuilder pb;

            // Detección del sistema operativo para construir el comando apropiado.
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                // Comando para obtener información detallada del sistema en Windows.
                pb = new ProcessBuilder("cmd.exe", "/c", "systeminfo");
            } else {
                // Comando equivalente en Linux/Unix para obtener información del kernel y sistema.
                pb = new ProcessBuilder("uname", "-a");
            }

            proceso = pb.start();
            
            // La salida de comandos de sistema en Windows puede usar codificaciones diferentes (ej. CP850).
            // Para una correcta visualización de caracteres especiales (tildes, etc.),
            // se especifica el charset del sistema al leer el stream.
            String defaultCharset = Charset.defaultCharset().name();

            System.out.println("--- INFORMACIÓN DEL SISTEMA ---");
            imprimir(proceso.getInputStream(), defaultCharset);

            System.out.println("\n--- ERRORES (si los hay) ---");
            imprimir(proceso.getErrorStream(), defaultCharset);

            // Espera a que el proceso finalice para obtener el código de salida.
            int exitCode = proceso.waitFor();
            System.out.println("\nCódigo de salida: " + exitCode);

        } catch (IOException e) {
            System.err.println("Error ejecutando el proceso: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("El proceso fue interrumpido: " + e.getMessage());
            Thread.currentThread().interrupt(); // Restablecer el estado de interrupción.
        }
    }

    /**
     * Lee un flujo de entrada (InputStream) con una codificación de caracteres específica
     * y lo imprime línea por línea en la consola.
     *
     * @param stream El InputStream a leer.
     * @param charsetName El nombre del charset a utilizar para la decodificación (ej. "UTF-8", "CP850").
     * @throws IOException Si ocurre un error durante la lectura.
     */
    private static void imprimir(java.io.InputStream stream, String charsetName) throws IOException {
        // Se usa un BufferedReader para una lectura eficiente del stream.
        // Se especifica el charset para evitar problemas de codificación con la salida del comando.
        try (BufferedReader br = new BufferedReader(new InputStreamReader(stream, charsetName))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        }
    }
}