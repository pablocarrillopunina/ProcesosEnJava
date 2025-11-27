package varioscomandos;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Clase que ejecuta un comando para mostrar el directorio de trabajo actual.
 * El comando se adapta automáticamente según el sistema operativo (Windows o Linux).
 */
public class DirectorioActual {

    /**
     * Método principal que inicia la ejecución del comando para mostrar el directorio actual.
     * <p>
     * Determina el comando correcto según el SO, lo ejecuta y muestra la salida estándar
     * y los errores por separado. Finalmente, imprime el código de salida del proceso.
     *
     * @param args Argumentos de la línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {
        // Obtiene el comando adecuado para el sistema operativo actual.
        String comando = obtenerComandoSegunSO();
        Process proceso = null;

        try {
            // Configura y lanza el proceso. Se divide el comando en partes por los espacios.
            ProcessBuilder pb = new ProcessBuilder(comando.split(" "));
            proceso = pb.start();

            // Muestra primero los posibles errores para un diagnóstico rápido.
            mostrarStream(proceso.getErrorStream(), "ERROR");

            // Muestra la salida estándar del comando.
            mostrarStream(proceso.getInputStream(), "SALIDA");
            
            // Espera a que el proceso termine para poder obtener un código de salida fiable.
            int exitCode = proceso.waitFor();
            System.out.println("Código de salida del proceso: " + exitCode);


        } catch (IOException e) {
            System.err.println("Hubo un problema al ejecutar el proceso: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("El proceso fue interrumpido: " + e.getMessage());
            Thread.currentThread().interrupt(); // Restablecer el estado de interrupción.
        }
    }

    /**
     * Devuelve el comando para obtener el directorio actual según el sistema operativo.
     * <p>
     * - En Windows: {@code cmd.exe /c cd} (el comando 'cd' sin argumentos muestra el directorio actual).
     * - En Linux/Unix: {@code pwd} (Print Working Directory).
     *
     * @return Un String con el comando a ejecutar.
     */
    private static String obtenerComandoSegunSO() {
        String os = System.getProperty("os.name").toLowerCase();

        if (os.contains("win")) {
            return "cmd.exe /c cd";
        } else {
            return "pwd";
        }
    }

    /**
     * Lee un flujo de entrada (InputStream) y lo muestra en consola, prefijando cada línea
     * con el tipo de stream (SALIDA o ERROR).
     *
     * @param stream El InputStream a leer (salida estándar o de error de un proceso).
     * @param tipo   Un String que identifica el tipo de stream (ej. "SALIDA", "ERROR").
     * @throws IOException Si ocurre un error durante la lectura del stream.
     */
    private static void mostrarStream(java.io.InputStream stream, String tipo) throws IOException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream))) {
            String linea;
            // Bucle que lee el stream línea por línea hasta que no haya más contenido.
            while ((linea = reader.readLine()) != null) {
                // Se evita imprimir líneas vacías para una salida más limpia.
                if (!linea.isBlank()) {
                    System.out.println("[" + tipo + "] " + linea);
                }
            }
        }
    }
}