package it.uniroma3.diadia;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Configuratore {
    private static final String FILE_PROPERTIES = "diadia.properties";
    private static Properties properties = new Properties();

    static {
        try (InputStream input = Configuratore.class.getClassLoader().getResourceAsStream(FILE_PROPERTIES)) {
            if (input == null) {
                System.err.println("Impossibile trovare " + FILE_PROPERTIES + ". Verranno usati i valori di default.");
            } else {
                properties.load(input);
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static int getCfuIniziali() {
        return Integer.parseInt(properties.getProperty("cfuIniziali", "20"));
    }

    public static int getPesoMaxBorsa() {
        return Integer.parseInt(properties.getProperty("pesoMaxBorsa", "10"));
    }
}