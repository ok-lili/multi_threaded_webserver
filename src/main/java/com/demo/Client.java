package com.demo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {
    public void run() throws IOException {
       try {
           int port = 8010;
           InetAddress address = InetAddress.getByName("localhost"); //server ka adrs (localhost=same machine)
           Socket socket = new Socket(address, port);//client socket bnaya -> server se connect
           PrintWriter toSocket = new PrintWriter(socket.getOutputStream());//server ko data send
           //data receive from server
           BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()));
           toSocket.println("hello from client");
           toSocket.flush();
           //server ka response read krna
           String response = fromSocket.readLine();
           System.out.println("response from socket is" + response);
           //close connection
           socket.close();
       } catch (Exception e) {
           e.printStackTrace();
       }
    }
    public static  void main(String[] args) throws IOException {
            Client client = new Client();
            client.run();
    }
}
