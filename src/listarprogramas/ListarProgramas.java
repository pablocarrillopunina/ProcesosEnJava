package listarprogramas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/**
 * Clase que lista los programas o ejecutables en directorios comunes del sistema.
 * La funcionalidad varía dependiendo del sistema operativo (Windows o Linux).
 */
public class ListarProgramas {

    /**
     * Método principal que ejecuta un comando para listar programas.
     * <p>
     * En Windows, ejecuta {@code cmd.exe /c dir "C:\Program files"} para listar el contenido de la carpeta "Archivos de Programa".
     * En sistemas basados en Linux, ejecuta {@code ls -l /bin} para listar los ejecutables en el directorio /bin.
     * <p>
     * El programa captura y muestra tanto la salida estándar del comando como los posibles errores que ocurran durante su ejecución.
     *
     * @param args Argumentos de la línea de comandos (no se utilizan en este programa).
     * @throws IOException Si ocurre un error al iniciar el proceso (por ejemplo, si el comando no se encuentra).
     */
    public static void main(String[] args) {
        // Se define el comando a ejecutar según el sistema operativo.
        String commandToListPrograms;

        // Comprueba si el sistema operativo es Windows para seleccionar el comando adecuado.
        if (System.getProperty("os.name").contains("Windows")) {
            commandToListPrograms = "cmd.exe /c dir \"C:\\Program files\"";
        } else {
            commandToListPrograms = "ls -l /bin";
        }

        // Se crea un ProcessBuilder con el comando y sus argumentos.
        ProcessBuilder processBuilder = new ProcessBuilder(commandToListPrograms.split(" "));
        
        try {
            // Inicia el proceso. Esto puede lanzar una IOException.
            Process process = processBuilder.start();

            // Se preparan lectores para la salida de errores y la salida estándar del proceso.
            InputStream errorStream = process.getErrorStream();
            BufferedReader errorReader = new BufferedReader(new InputStreamReader(errorStream));

            InputStream inputStream = process.getInputStream();
            BufferedReader outputReader = new BufferedReader(new InputStreamReader(inputStream));

            String line;

            // Bucle para leer y mostrar la salida de error, si la hubiera.
            // Esto es importante para diagnosticar problemas si el comando falla.
            System.out.println("--- ERRORES (si los hay) ---");
            while ((line = errorReader.readLine()) != null) {
                System.out.println(line);
            }

            // Bucle para leer y mostrar la salida estándar del comando.
            System.out.println("--- SALIDA DEL COMANDO ---");
            while ((line = outputReader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            // Manejo de la excepción si el proceso no puede ser lanzado.
            // Esto puede ocurrir si el comando no existe o si hay problemas de permisos.
            System.err.println("Error al ejecutar el comando. Causa: " + e.getMessage());
            e.printStackTrace();
        }
    }
}