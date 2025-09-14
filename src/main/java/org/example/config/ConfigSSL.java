package org.example.config;

import org.example.helpers.PropertiesManager;



public class ConfigSSL {
    private static String CERTIFICATE_PATH = "CERTIFICATE_PATH";
    private static String CERTIFICATE_PASSWORD = "CERTIFICATE_PASSWORD";
    public static void configure() {

        PropertiesManager p = new PropertiesManager();
        String certificateRoute = p.getProperty(CERTIFICATE_PATH);
        String certificatePassword = p.getProperty(CERTIFICATE_PASSWORD);
        System.setProperty("javax.net.ssl.keyStore",certificateRoute);
        System.setProperty("javax.net.ssl.keyStorePassword", certificatePassword);
        System.setProperty("javax.net.ssl.keyStoreType", "PKCS12");
        System.setProperty("javax.net.ssl.trustStore",certificateRoute);
        System.setProperty("javax.net.ssl.trustStorePassword", certificatePassword);
        System.setProperty("javax.net.ssl.trustStoreType", "PKCS12");

    }



}
