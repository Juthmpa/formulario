// Define el paquete donde se encuentra la clase
package servlet;

// Importa la clase ServletException del paquete jakarta.servlet
import jakarta.servlet.ServletException;
// Importa la anotación WebServlet para mapear el servlet
import jakarta.servlet.annotation.WebServlet;
// Importa la clase base HttpServlet para crear servlets HTTP
import jakarta.servlet.http.HttpServlet;
// Importa la interfaz HttpServletRequest para manejar la solicitud HTTP
import jakarta.servlet.http.HttpServletRequest;
// Importa la interfaz HttpServletResponse para manejar la respuesta HTTP
import jakarta.servlet.http.HttpServletResponse;
// Importa la clase IOException para manejar errores de entrada/salida
import java.io.IOException;
// Importa la clase PrintWriter para escribir la respuesta
import java.io.PrintWriter;

// Anotación que mapea este servlet a la URL "/servletFormulario"
@WebServlet("/servletFormulario")
// Declaración de la clase Formulario que extiende HttpServlet
public class Formulario extends HttpServlet {
    // Sobrescribe el métodos doPost para manejar solicitudes POST
    @Override
    // Define el métodos doPost que recibe la solicitud y la respuesta
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Establece el tipo de contenido de la respuesta como HTML
        resp.setContentType("text/html");

        // Obtiene el parámetro "usuario" de la solicitud
        String usuario = req.getParameter("usuario");
        // Obtiene el parámetro "password" de la solicitud
        String password = req.getParameter("password");

        // Define una cadena con la clave guardada en el sistema
        String clave = "202510";

        // Obtiene un objeto PrintWriter para enviar la respuesta al cliente
        PrintWriter out = resp.getWriter();

        // Comienza a generar la respuesta HTML escribiendo la declaración DOCTYPE
        out.println("<!DOCTYPE html>");
        // Escribe la etiqueta de apertura del elemento html
        out.println("<html>");
        // Escribe la etiqueta de apertura del elemento head
        out.println("<head>");
        // Escribe la etiqueta title con el título de la página
        out.println("<title>Resultado del Formulario</title>");
        // Escribe la etiqueta de cierre del elemento head
        out.println("</head>");
        // Escribe la etiqueta de apertura del elemento body
        out.println("<body>");
        // Escribe un encabezado principal
        out.println("<h1>Resultado de la Validación</h1>");

        // Comienza la lógica de comparación de contraseñas
        // Verifica que la contraseña no sea nula y si es igual a la clave guardada
        if (password != null && password.equals(clave)) {
            // Si la contraseña es correcta, escribe un mensaje de bienvenida en verde
            out.println("<h2 style='color:green;'>Bienvenido a mi aplicación, " + usuario + ".</h2>");
            // Si la contraseña no es correcta
        } else {
            // Escribe un mensaje de no autorizado en rojo
            out.println("<h2 style='color:red;'>No estás autorizado a ver el contenido.</h2>");
        }

        // Escribe la etiqueta de cierre del elemento body
        out.println("</body>");
        // Escribe la etiqueta de cierre del elemento html
        out.println("</html>");

        /*
         * La aplicación debe comparar la contraseña que se ingreso con la que se
         * guardo si las contraseñas son iguales tiene que mostrarme un mensaje que diga
         * Bienvenido a mi aplicación y me muestra el nombre del usuario
         * Caso contrario me muestre un mensaje que diga No estas autorizado a ver el contenido
         * */

        /*
         * Crear una aplicación web donde el usuario mediante un formulario ingrese los siguinetes datos
         * Nombre->Tipo String
         * Apellido->Tipo String
         * Número de cédula -> Tipo String y tamaño de 10
         * Carrera a la que pertenece mediante un un select las carreas que deben estar en el select son las
         * siguientes: Desarrollo de software, Marketing, Multimedia, Veterinaria
         * Fecha de nacimiento:
         * Procesar los datos en un Servlet:
         * 1. Verificar si la cédula ingresada es válida o no
         * 2. Calcular la edad del estudiante y mostrarla en el siguiente formato:
         * años, meses y dias.
         * Entregables: formato de tareas, onde se tendra el código copiado y pegado, salida en pantalla
         * con el enlace de github. En formato pdf*/

    }
}
