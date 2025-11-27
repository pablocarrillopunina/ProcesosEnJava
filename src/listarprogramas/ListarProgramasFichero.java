package listarprogramas;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Clase que lista los programas o ejecutables en directorios comunes del sistema
 * y guarda el resultado en un fichero de texto.
 * La funcionalidad varía dependiendo del sistema operativo (Windows o Linux).
 */
public class ListarProgramasFichero {

    /**
     * Método principal que ejecuta un comando para listar programas y guarda la salida en "programas_instalados.txt".
     * <p>
     * En Windows, ejecuta {@code cmd.exe /c dir "C:\Program Files"} para listar el contenido de "Archivos de Programa".
     * En sistemas basados en Linux, ejecuta {@code ls -l /bin} para listar los ejecutables en el directorio /bin.
     * <p>
     * El programa crea un fichero llamado {@code programas_instalados.txt} y escribe en él tanto la
     * salida estándar del comando como los posibles errores. Finalmente, añade el código de salida del proceso.
     * 
     * @param args Argumentos de la línea de comandos (no se utilizan).
     */
    public static void main(String[] args) {
        // Comprueba si el sistema operativo es Windows para determinar el comando a ejecutar.
        boolean esWindows = System.getProperty("os.name").toLowerCase().contains("win");
        ProcessBuilder pb;

        if (esWindows) {
            // Comando para Windows: listar el directorio "Program Files".
            pb = new ProcessBuilder("cmd.exe", "/c", "dir", "C:\\Program Files");
        } else {
            // Comando para Linux/Unix: listar el contenido de /bin.
            pb = new ProcessBuilder("ls", "-l", "/bin");
        }

        try {
            // Inicia el proceso. Puede lanzar IOException si hay problemas.
            Process process = pb.start();

            // Se crea un FileWriter para escribir en el fichero.
            // El 'false' indica que el fichero se sobrescribirá si ya existe.
            try (FileWriter writer = new FileWriter("programas_instalados.txt", false)) {

                writer.write("=== LISTADO DE PROGRAMAS INSTALADOS ===\n\n");

                // Bloque para leer la salida estándar del proceso.
                try (BufferedReader salida = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                    String linea;
                    while ((linea = salida.readLine()) != null) {
                        writer.write(linea + "\n");
                    }
                }

                // Bloque para leer la salida de error del proceso.
                writer.write("\n=== ERRORES (si los hay) ===\n\n");
                try (BufferedReader errores = new BufferedReader(new InputStreamReader(process.getErrorStream()))) {
                    String linea;
                    while ((linea = errores.readLine()) != null) {
                        writer.write(linea + "\n");
                    }
                }
                
                // Espera a que el proceso termine para obtener el código de salida.
                int exitCode = process.waitFor();

                // Escribe el código de salida del proceso. 0 suele indicar éxito.
                writer.write("\nCódigo de salida del proceso: " + exitCode);

            } // El try-with-resources se encarga de cerrar el FileWriter automáticamente.

            System.out.println("Fichero generado correctamente: programas_instalados.txt");

        } catch (IOException e) {
            // Error al iniciar el proceso (ej. comando no encontrado, problemas de permisos).
            System.err.println("Error al ejecutar el proceso o escribir en el fichero. Causa: " + e.getMessage());
            e.printStackTrace();
        } catch (InterruptedException e) {
            // Esta excepción se lanza si el hilo actual es interrumpido mientras espera a que el proceso termine.
            System.err.println("El proceso fue interrumpido. Causa: " + e.getMessage());
            Thread.currentThread().interrupt(); // Restablece el estado de interrupción del hilo.
        }
    }
}