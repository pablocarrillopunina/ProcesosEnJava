# Práctica: Ejecución de Procesos y Comandos del Sistema en Windows

## Descripción

Este proyecto es una práctica de la asignatura de Programación de Servicios y Procesos. El objetivo principal es familiarizarse con la creación y gestión de procesos en sistemas operativos Windows utilizando Java. A través de varios programas sencillos, se explora cómo ejecutar comandos del sistema para obtener información y realizar tareas básicas de red.

## Programas Desarrollados

A continuación se describen los programas incluidos en esta práctica. Cada uno de ellos está diseñado para ejecutar un comando específico del sistema y mostrar su salida.

### 1. Directorio Actual
- **Descripción:** Muestra la ruta completa del directorio de trabajo actual.
- **Comando utilizado:** `cmd /C cd`

### 2. Información del Sistema
- **Descripción:** Obtiene y muestra información general sobre la configuración del sistema operativo. *Nota: La salida real de este comando puede ser muy extensa y detallada. Por seguridad, no se incluye ningún dato real en este repositorio.*
- **Comando utilizado:** `systeminfo`

### 3. Fecha Actual
- **Descripción:** Muestra la fecha actual del sistema en formato corto.
- **Comando utilizado:** `date /T`

### 4. Listado de Programas Instalados
- **Descripción:** Genera una lista de las aplicaciones instaladas en el sistema. Para ello, utiliza un comando de PowerShell que consulta el registro de Windows. *Nota: La lista de programas es específica de cada sistema y no se comparten datos reales.*
- **Comando utilizado:** `powershell.exe "Get-ItemProperty HKLM:\Software\Wow6432Node\Microsoft\Windows\CurrentVersion\Uninstall\* | Select-Object DisplayName, DisplayVersion, Publisher, InstallDate | Format-Table –AutoSize"`

### 5. Ping a un Dominio
- **Descripción:** Realiza una prueba de conectividad de red enviando paquetes ICMP a un dominio especificado (por ejemplo, `google.com`) y muestra el resultado.
- **Comando utilizado:** `ping google.com`

## Comandos Utilizados

Aquí se explica brevemente la función de cada comando empleado en los programas de Java:

- ### `cmd /C <comando>`
  Inicia una nueva instancia del intérprete de comandos de Windows (`cmd.exe`), ejecuta el `<comando>` especificado y, una vez finalizado, termina la instancia. Es una forma estándar de ejecutar comandos del sistema desde un proceso externo.

- ### `cd`
  Comando que, cuando se ejecuta sin parámetros, muestra la ruta del directorio actual.

- ### `systeminfo`
  Muestra información detallada sobre el hardware y el software del sistema, incluyendo la versión del sistema operativo, el procesador, la memoria RAM y las actualizaciones instaladas.

- ### `date /T`
  Muestra la fecha actual del sistema sin solicitar una nueva fecha para establecer. La opción `/T` es clave para evitar que el programa se quede esperando una entrada del usuario.

- ### `powershell.exe "<comando>"`
  Ejecuta un comando o script utilizando PowerShell, la consola avanzada y lenguaje de scripting de Windows. Se utiliza en esta práctica para acceder a información que no está fácilmente disponible a través de `cmd.exe`, como la lista de programas instalados.

- ### `ping <dominio>`
  Herramienta de diagnóstico de red que comprueba la conectividad con otro equipo o servidor en una red IP. Envía paquetes de solicitud de eco y espera las respuestas para medir el tiempo de ida y vuelta y la pérdida de paquetes.

## Reflexión Final

Esta práctica ha sido fundamental para comprender el concepto de proceso y cómo un programa principal puede crear y gestionar procesos hijos para delegar tareas en el sistema operativo. Se ha aprendido a:

- Utilizar la clase `ProcessBuilder` en Java para configurar y lanzar comandos externos.
- Capturar y gestionar los flujos de entrada y salida (`InputStream`, `OutputStream`) de un proceso para leer sus resultados o enviarle datos.
- Diferenciar entre ejecutar comandos simples con `cmd.exe` y utilizar herramientas más potentes como `powershell.exe` para tareas complejas.
- La importancia de manejar adecuadamente la finalización de los procesos y controlar posibles errores durante su ejecución.
