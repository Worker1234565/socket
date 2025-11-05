/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package SocketServer;

/**
 *
 * @author Student
 */
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class SocketServer {
  
  public static final int SERVER_PORT = 50001;

  public static void main (String[] args){
    
    try {
      ServerSocket server = new ServerSocket(SERVER_PORT);
      Socket clientConn = server.accept();
      DataOutputStream serverOutput = new DataOutputStream(clientConn.getOutputStream());
      serverOutput.writeBytes("Java revisited\n");
      clientConn.close();
    }
    catch (IOException e) {
      e.printStackTrace();
    }
    
  }
  
}

