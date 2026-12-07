import java.io.*;
import java.net.*;
public class Server {
    public static void main(String[] args){
        Server myServer = new Server();
        myServer.run();
    }
    
    public void run() {
        try(
                ServerSocket serverSocket = new ServerSocket(5525);
                PrintWriter logfile = new PrintWriter(new FileOutputStream("prog2.log",true),true)
        ) {
            System.out.println("Server listening on port 5525");
            
            while(true){
                try{
                    Socket clientSocket = serverSocket.accept();
                    ServerThread newThread = new ServerThread(clientSocket,logfile);
                    newThread.start();
                } catch (Exception e){
                    System.err.println("Server Exception " + e);
                }
            }
        } catch (Exception e) {
            System.err.println("Server Start Exception" + e);
        }
    }
}
