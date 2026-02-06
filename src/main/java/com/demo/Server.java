package com.demo;

import java.io.IOException;
import java.io.InputStreamReader;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {
    public Consumer<Socket> getConsumer(){
        return (clientSocket)->{
            try{
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
                toClient.println("hello from the server");
                // flush() method in the PrintWriter class is used to clear the stream of any characters that may be buffered.
                toClient.flush();
                toClient.close();
                clientSocket.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }
    public void run() throws IOException {
        int port = 8010;

            //serverSocket create (listenning mode)
            ServerSocket socket = new ServerSocket(port);
            while(true) { //singe threaded
                //client ka wait
                System.out.println("server is listening on port"+port);
                Socket clientSocket= socket.accept();
                System.out.println("client connected"+clientSocket.getInetAddress());
                Thread thread = new Thread(()->getConsumer().accept(clientSocket));
                thread.start();
            }


    }
    public static void main(String[] args) throws IOException {
        Server server = new Server(); //cuz run is static method to instance bnana prega
        server.run();
    }

}
