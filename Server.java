package lesson13;



import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

	public static void main(String[] args) {
	
		Boolean bool=true;
		
			
		try (ServerSocket server = new ServerSocket(5000)) {
			System.out.println("server is running...");
			while(bool) {
				Socket socket = server.accept();
			
				System.out.println("malki is connected...");
				
				DataInputStream in = new DataInputStream(socket.getInputStream());
				DataOutputStream out = new DataOutputStream(socket.getOutputStream());
				
				String name = in.readUTF();
				out.writeUTF("hello "+ name);
				
				in.close();
				out.close();
				socket.close();
				
			}}
		 catch (IOException e) {
			e.printStackTrace();
		}
	
		
	}
	}
