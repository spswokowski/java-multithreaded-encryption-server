import java.io.*;
import java.net.*;
import java.util.*;
class ServerThread extends Thread{
    private Socket clientSocket;
    private PrintWriter socketWriter;
    private PrintWriter logfile;
    private BufferedReader socketReader;
    
    public ServerThread(Socket clientSocket, PrintWriter logfile){
        this.clientSocket = clientSocket;
        this.logfile = logfile;
    }
    
    @Override
    public void run(){
        int clientPort = clientSocket.getPort();
        
        synchronized (logfile) {
            logfile.println("Got a connection: " + new Date().toString() + " " + clientSocket.getInetAddress() + " Port: " + clientPort);
        }
            try {
                socketWriter = new PrintWriter(clientSocket.getOutputStream(),true);
                socketReader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                String message;
                while((message = socketReader.readLine()) != null){
                    synchronized (logfile) {
    logfile.println("Received from Client: " + message);
}
                    if (message.equalsIgnoreCase("quit")){
                        socketWriter.println("Good Bye!");
                        break;
                    }
                    PolyAlphabet cipher = new PolyAlphabet();
                    String encrypted = cipher.encrypt(message);
                    socketWriter.println(encrypted);
                }
            } catch (Exception e) {
                synchronized (logfile) {
                    logfile.println("ServerThread Exception: " + e);
                }
            } finally {
                try {
                    clientSocket.close();
                } catch (IOException e) {
                    synchronized (logfile){
                        logfile.println("Socket Close Exception: " + e);
                    }
                }
                
                synchronized (logfile) {
                    logfile.println("Connection closed. Port: " + clientPort);
                }
            }
    }
    
}
