package org.example.helpers;


import lombok.Data;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

@Data
public class PropertiesManager {
    private Properties properties;
    private final String CONFIGURATION_PROPERTIES ="configuration.properties";

    public PropertiesManager(){
        properties = new Properties();
        try{
            properties.load(new FileInputStream(new File(CONFIGURATION_PROPERTIES)));

        }catch(Exception e){
            System.out.println("Error al cargar las propiedades de configuracion ");
        }
    }

    public String getProperty(String propertyName){
        return properties.getProperty(propertyName);
    }

}
