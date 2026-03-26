package my.first.program;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PropertyReader {

    private static final Logger LOGGER = Logger.getLogger(PropertyReader.class.getName());

    private static final Properties properties = loadProperties();

    private static Properties loadProperties() {
        Properties properties = new Properties();

        try (InputStream input = Files.newInputStream(Paths.get("config.properties"))) {
            properties.load(input);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Ошибка при загрузке файла свойств config.properties", e);
        }
        return properties;
    }
    public static String getProperty(String propertyKey) {
        return properties.getProperty(propertyKey);
    }
}