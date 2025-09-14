package org.example.logic;

import org.example.dto.FastaFile;
import org.example.dto.Person;
import org.example.enums.ActionEnum;
import org.example.helpers.FastaManager;
import org.example.helpers.PropertiesManager;
import org.example.helpers.ProtocolManager;
import org.example.network.TCPClient;


import java.util.Scanner;

public class Application {

    private TCPClient tcpClient;
    private final String SERVER_IP="SERVER_IP";
    private final String SERVER_PORT="SERVER_PORT";
    private ProtocolManager pm;
    public Application(){
        PropertiesManager p = new PropertiesManager();
        this.pm = new ProtocolManager();
        this.tcpClient = new TCPClient(p.getProperty(SERVER_IP), Integer.parseInt(p.getProperty(SERVER_PORT)));

    }

    public void runApp() {
        Scanner in = new Scanner(System.in);
        String menu = """
                1. Create Person
                2. Update Person Metadata
                3. Update Person Genome
                4. Consult Person Id
                5. Delete Person
                6. Exit Application
                """;

        int choice;
        do {
            System.out.println(menu);
            choice = in.nextInt();
            switch (choice) {
                case 1 -> {
                    Person person = this.readPersonInfo(false, false);
                    String message = this.pm.buildMessage(ActionEnum.CREATE_PERSON, person);
                    String response = tcpClient.sendMessage(message);
                    System.out.println("Respuesta del Servidor: " + response);

                    break;
                }
                case 2 -> {

                    Person person = this.readPersonInfo(true, false);
                    String message = this.pm.buildMessage(ActionEnum.UPDATE_PERSON_METADATA, person);
                    String response = tcpClient.sendMessage(message);
                    System.out.println("Respuesta del Servidor: " + response);
                    break;
                }
                //Actualizacion genoma
                case 3 ->{
                    Person person = this.readPersonInfo(false, true);
                    String message = this.pm.buildMessage(ActionEnum.UPDATE_PERSON_GENOME, person);
                    String response = tcpClient.sendMessage(message);
                    System.out.println("Respuesta del Servidor: " + response);
                    break;
                }

                case 4 -> {
                    Person person = this.readPersonId() ;
                    String message = this.pm.buildMessage(ActionEnum.CONSULT_PERSON_ID, person);
                    String response = tcpClient.sendMessage(message);
                    System.out.println("Respuesta del Servidor: " + response);
                    break;
                }

                case 5 -> {
                    Person person = this.readPersonId() ;
                    String message = this.pm.buildMessage(ActionEnum.DELETE_PERSON, person);
                    String response = tcpClient.sendMessage(message);
                    System.out.println("Respuesta del Servidor: " + response);
                    break;
                }



            }


        } while (choice != 6);

    }
    private Person readPersonInfo(boolean isMetadata, boolean isGenomeUpdate) {
        Scanner in = new Scanner(System.in);
        Person person = new Person();
        if (!isGenomeUpdate) {
            System.out.println("Ingresa el documento: ");
            person.setDocument(in.nextLine());
            System.out.println("Ingresa nombre completo: ");
            person.setFullname(in.nextLine());
            System.out.println("Ingresa la edad: ");
            person.setAge(Integer.parseInt(in.nextLine()));
            System.out.println("Ingresa tu genero: ");
            person.setSex(in.nextLine());
            System.out.println("Ingresa el correo: ");
            person.setContactEmail(in.nextLine());
            System.out.println("Ingresa la fecha de registro: ");
            person.setRegistrationDate(in.nextLine());
            System.out.println("Ingresa notas medicas");
            person.setClinicalNotes(in.nextLine());
        }

        if (!isMetadata || isGenomeUpdate) {
            if(isGenomeUpdate){
                System.out.println("Ingresa de documento: ");
                person.setDocument(in.nextLine());
            }
            System.out.println("Ingresa la ruta del genoma");
            FastaFile fastaFile = FastaManager.readFasta(in.nextLine());
            person.setGenome(fastaFile);
        }


        return person;

    }

    private Person readPersonId() {
        Scanner in = new Scanner(System.in);
        Person person = new Person();
        System.out.println("Ingresa el documento: ");
        person.setDocument(in.nextLine());

        return person;
    }



}

