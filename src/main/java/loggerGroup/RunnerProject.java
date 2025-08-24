package loggerGroup;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;

import static java.util.logging.Level.INFO;

public final class RunnerProject {

    /*Esta clase sirve para declarar la clase LLOGGER que utilizaremos para poner nuestros logs*/
    private static final Logger LOGGER = Logger.getLogger(RunnerProject.class.getName());

    public static void main(String[] args) {
        /*Seteo del tipo de log que se quiere. Esto sirve para saber los logs que se visualizarán*/
        LOGGER.setLevel(INFO);
        //LOGGER.setLevel(OFF); //Si se utiliza OFF se desactivarán todos los logs
        //LOGGER.setLevel(OFF);  //Si se utiliza ALL, se activan todos los logs, pero ojo, que por defecto los entornos de desarrollo solo recogen hasta INFO
        LOGGER.setUseParentHandlers(false); //Para determinar si los logs se trasladas dentro de los padres o no.

        // Crear un ConsoleHandler propio para indicar el nivel que queremos activar. Con eso se activan todos.
        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.ALL);   // 👈 Muy importante: mostrar todo
        LOGGER.addHandler(handler);

        if (LOGGER.isLoggable(INFO)) {
            //Probar todos los loggers para ver como se ven
            LOGGER.severe("Hello and welcome!");
            LOGGER.warning("Hello and welcome!");
            LOGGER.info("Hello and welcome!");
            LOGGER.config("Hello and welcome!");
            LOGGER.fine("Hello and welcome!");
            LOGGER.finer("Hello and welcome!");
            LOGGER.finest("Hello and welcome!");

        }
        for (int i = 1; i <= 5; i++) {
            if (LOGGER.isLoggable(INFO)) {
                LOGGER.info("i = " + i);
            }
        }
    }
    // Constructor privado para que no se pueda instanciar
    private RunnerProject() {
        throw new UnsupportedOperationException("Clase de utilidad, no instanciable");
    }
}