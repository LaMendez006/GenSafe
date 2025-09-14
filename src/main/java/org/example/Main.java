package org.example;

import org.example.config.ConfigSSL;
import org.example.helpers.PropertiesManager;
import org.example.logic.Application;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ConfigSSL.configure();
        Application application = new Application();
        application.runApp();

    }
}