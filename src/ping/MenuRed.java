package ping;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

/**
 * Clase que proporciona un menú interactivo para ejecutar varios comandos de red.
 * El programa es compatible con Windows y sistemas basados en Linux, adaptando
 * los comandos según el sistema operativo detectado.
 */
public class MenuRed {

    /**
     * Método principal que gestiona el bucle del menú y las selecciones del usuario.
     *
     * @param args Argumentos de la línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        // Bucle 'do-while' para mostrar el menú hasta que el usuario elija la opción de salir (0).
        do {
            mostrarMenu();
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpia el buffer del scanner para evitar problemas con la siguiente lectura.

            switch (opcion) {
                case 1 -> ejecutarPing(scanner);
                case 2 -> mostrarConfigRed();
                case 3 -> mostrarTablaRutas();
                case 0 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
        scanner.close(); // Se cierra el scanner al final del programa.
    }

    /**
     * Muestra el menú de opciones en la consola.
     */
    private static void mostrarMenu() {
        System.out.println("\n===== MENU DE COMANDOS DE RED =====");
        System.out.println("1. Hacer ping a una URL");
        System.out.println("2. Mostrar configuración de red");
        System.out.println("3. Mostrar tabla de rutas");
        System.out.println("0. Salir");
        System.out.println("====================================");
    }

    /**
     * Pide al usuario una URL o IP y ejecuta el comando 'ping'.
     * <p>
     * - En Windows, ejecuta: {@code ping -n 4 [url]} (4 intentos).
     * - En Linux, ejecuta: {@code ping -c 4 [url]} (4 intentos).
     *
     * @param scanner Objeto Scanner para leer la entrada del usuario.
     */
    private static void ejecutarPing(Scanner scanner) {
        System.out.print("Introduce una URL o IP: ");
        String url = scanner.nextLine();

        ProcessBuilder pb = esWindows()
                ? new ProcessBuilder("cmd.exe", "/c", "ping", "-n", "4", url)
                : new ProcessBuilder("ping", "-c", "4", url);

        ejecutarProceso(pb);
    }

    /**
     * Ejecuta el comando para mostrar la configuración de red.
     * <p>
     * - En Windows, ejecuta: {@code ipconfig}.
     * - En Linux, ejecuta: {@code ifconfig}.
     */
    private static void mostrarConfigRed() {
        ProcessBuilder pb = esWindows()
                ? new ProcessBuilder("cmd.exe", "/c", "ipconfig")
                : new ProcessBuilder("ifconfig");

        ejecutarProceso(pb);
    }

    /**
     * Ejecuta el comando para mostrar la tabla de enrutamiento del sistema.
     * <p>
     * - En Windows, ejecuta: {@code route print}.
     * - En Linux, ejecuta: {@code ip route}.
     */
    private static void mostrarTablaRutas() {
        ProcessBuilder pb = esWindows()
                ? new ProcessBuilder("cmd.exe", "/c", "route", "print")
                : new ProcessBuilder("ip", "route");

        ejecutarProceso(pb);
    }

    /**
     * Método genérico que recibe un ProcessBuilder, lo ejecuta y muestra su salida y errores.
     *
     * @param pb El ProcessBuilder configurado con el comando a ejecutar.
     */
    private static void ejecutarProceso(ProcessBuilder pb) {
        try {
            // Inicia el proceso. Puede lanzar IOException.
            Process proceso = pb.start();

            // Imprime la salida estándar del proceso.
            System.out.println("\n--- SALIDA DEL COMANDO ---");
            imprimirStream(proceso.getInputStream());

            // Imprime la salida de error del proceso, si la hay.
            System.out.println("\n--- ERRORES (si los hay) ---");
            imprimirStream(proceso.getErrorStream());
            
            // Espera a que el proceso termine y obtiene su código de salida.
            int exitCode = proceso.waitFor();
            System.out.println("\nCódigo de salida: " + exitCode);

        } catch (IOException e) {
            // Se captura si hay un error al iniciar el comando (ej. no encontrado).
            System.err.println("Error al ejecutar el comando. Causa: " + e.getMessage());
        } catch (InterruptedException e) {
            // Se captura si el hilo es interrumpido mientras espera.
            System.err.println("El proceso fue interrumpido. Causa: " + e.getMessage());
            Thread.currentThread().interrupt(); // Restablece el estado de interrupción.
        }
    }

    /**
     * Lee un flujo de entrada (InputStream) y lo imprime línea por línea en la consola.
     *
     * @param stream El InputStream a leer (puede ser la salida estándar o de error de un proceso).
     * @throws IOException Si ocurre un error durante la lectura del stream.
     */
    private static void imprimirStream(java.io.InputStream stream) throws IOException {
        // Se usa un BufferedReader para una lectura eficiente.
        try (BufferedReader br = new BufferedReader(new InputStreamReader(stream))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        }
    }

    /**
     * Comprueba si el sistema operativo actual es Windows.
     *
     * @return {@code true} si el nombre del SO contiene "win", {@code false} en caso contrario.
     */
    private static boolean esWindows() {
        return System.getProperty("os.name").toLowerCase().contains("win");
    }
}