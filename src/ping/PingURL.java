package ping;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

/**
 * Clase que permite al usuario lanzar un comando 'ping' a una URL o dirección IP
 * introducida por teclado.
 * El programa adapta el comando para funcionar tanto en Windows como en Linux.
 */
public class PingURL {

    /**
     * Método principal que solicita una URL, ejecuta el comando 'ping' y muestra el resultado.
     * <p>
     * El comando varía según el sistema operativo:
     * - En Windows: se ejecuta {@code ping -n 4 [url]}, que envía 4 paquetes.
     * - En Linux: se ejecuta {@code ping -c 4 [url]}, que también envía 4 paquetes.
     * <p>
     * El programa captura y muestra tanto la salida estándar como los errores que puedan ocurrir
     * durante la ejecución del comando.
     *
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce una URL o IP para hacer ping: ");
        String url = scanner.nextLine();
        scanner.close();

        // Determina si el sistema operativo es Windows.
        boolean esWindows = System.getProperty("os.name").toLowerCase().contains("win");

        ProcessBuilder pb;

        // Construye el comando 'ping' apropiado para el sistema operativo.
        if (esWindows) {
            // Para Windows, se usa 'cmd.exe /c' para ejecutar el comando.
            // '-n 4' especifica que se envíen 4 paquetes de ping.
            pb = new ProcessBuilder("cmd.exe", "/c", "ping", "-n", "4", url);
        } else {
            // Para Linux, el comando es directo.
            // '-c 4' cumple la misma función que '-n 4' en Windows.
            pb = new ProcessBuilder("ping", "-c", "4", url);
        }

        System.out.println("--- Ejecutando ping a " + url + " ---");
        try {
            // Inicia el proceso. Puede lanzar una IOException.
            Process proceso = pb.start();

            // Bloque para leer la salida estándar del comando.
            System.out.println("\n--- SALIDA DEL COMANDO ---");
            try (BufferedReader salida = new BufferedReader(new InputStreamReader(proceso.getInputStream()))) {
                String linea;
                while ((linea = salida.readLine()) != null) {
                    System.out.println(linea);
                }
            }

            // Bloque para leer la salida de error, si la hubiera.
            System.out.println("\n--- ERRORES (si los hay) ---");
            try (BufferedReader errores = new BufferedReader(new InputStreamReader(proceso.getErrorStream()))) {
                String linea;
                while ((linea = errores.readLine()) != null) {
                    System.err.println(linea); // Se imprime en el stream de error estándar.
                }
            }
            
            // Espera a que el proceso termine y obtiene el código de salida.
            int exitCode = proceso.waitFor();
            System.out.println("\n--- Proceso terminado con código de salida: " + exitCode + " ---");


        } catch (IOException e) {
            // Captura errores relacionados con la ejecución del proceso (ej. comando no encontrado).
            System.err.println("No se pudo ejecutar el ping. Causa: " + e.getMessage());
        } catch (InterruptedException e) {
            // Captura si el hilo es interrumpido mientras espera que el proceso termine.
            System.err.println("El proceso de ping fue interrumpido. Causa: " + e.getMessage());
            Thread.currentThread().interrupt(); // Restablece el estado de interrupción del hilo.
        }
    }
}