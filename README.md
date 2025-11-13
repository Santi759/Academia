# 🎓 Simulador de Gestión de Academia (Java)

Este proyecto es una aplicación **Java** diseñada para simular la gestión de una academia o institución educativa. Se centra en la capa de persistencia y la estructura de datos, utilizando tecnologías modernas para el manejo eficiente de la información.

## ⚙️ Tecnologías Clave

| Tecnología | Descripción |
| :--- | :--- |
| **Java** | Lenguaje principal de desarrollo. |
| **JPA (Java Persistence API)** | Se utiliza para la **persistencia de datos** y el mapeo objeto-relacional (ORM), facilitando la interacción con la base de datos a través de entidades. |
| **Lombok** | Herramienta que simplifica el código Java mediante anotaciones para generar automáticamente *getters*, *setters*, constructores y otros métodos, reduciendo el *boilerplate* code. |
| **MySQL** | Base de datos relacional utilizada para el **almacenamiento y carga de los archivos** de la simulación de la academia. |

## ✨ Características Principales

* **Modelado de Entidades:** Implementación de modelos de la academia (ej. Estudiantes, Cursos, Profesores) como entidades JPA.
* **Código Limpio:** Uso de Lombok para mantener las clases de entidad claras y concisas.
* **Persistencia:** Capacidad de **cargar y guardar el estado** de la academia directamente en la base de datos MySQL.

## 🚀 Puesta en Marcha (Configuración)

1.  **Clonar el Repositorio:**
    ```bash
    
    ```
2.  **Configurar la Base de Datos:**
    * Asegúrate de tener un servidor MySQL en ejecución.
    * Crea una base de datos.
    * **Actualiza el archivo de configuración** (`application.properties` o similar) con las credenciales y el nombre de tu base de datos MySQL.
3.  **Ejecutar:**
    * Compila y ejecuta la aplicación a través de tu IDE (IntelliJ, Eclipse) o usando Maven/Gradle.

4. **Archivos**
   * En la rama Master está el código completo y en la main hay un rar para bajarlo y extraerlo
