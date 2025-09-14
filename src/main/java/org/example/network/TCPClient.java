package org.example.network;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class TCPClient {

    private String serverAddress;
    private int serverPort;
    private SSLSocket clientSocket;
    private DataInputStream dataInputStream;
    private DataOutputStream dataOutputStream;

    public TCPClient(String serverAddress, int serverPort) {
        this.serverAddress = serverAddress;
        this.serverPort = serverPort;
    }

    public void connect() throws IOException {
        SSLSocketFactory sslSocketFactory = (SSLSocketFactory) SSLSocketFactory.getDefault();
        this.clientSocket = (SSLSocket) sslSocketFactory.createSocket(serverAddress, serverPort);
        System.out.println("Conectando con el servidor: " + this.serverAddress + ":" + this.serverPort);
        this.dataInputStream = new DataInputStream(this.clientSocket.getInputStream());
        this.dataOutputStream = new DataOutputStream(this.clientSocket.getOutputStream());

    }

    public String sendMessage(String payload){
        String response = "Error";
        try {
            this.connect();
            System.out.println("Enviando Mensaje: "+payload);
            this.dataOutputStream.writeUTF(payload);
            response = this.dataInputStream.readUTF();
            System.out.println("Respuesta recibida: "+response);
        }catch (IOException e){
            System.out.println("Error de conexion: "+e.getMessage());

        }finally{
            this.closeConnection();
        }

        return response;
    }

    public void closeConnection(){
        try{
            if (this.dataInputStream != null) this.dataInputStream.close();
            if (this.dataOutputStream !=null) this.dataOutputStream.close();
            if (this.clientSocket !=null) this.clientSocket.close();
        }catch (IOException e){
            System.out.println("Error al cerrar la conexion: "+e.getMessage());
        }
    }


}
