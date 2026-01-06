package lesson13;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;


public class MyClient {

	public static void main(String[] args) {
		try {
		Socket soket= new Socket("10.0.0.5", 5000);
		DataInputStream in =new DataInputStream(soket.getInputStream());
		DataOutputStream out= new DataOutputStream(soket.getOutputStream());
        out.writeUTF("malka gadlowitz");
        String anser= in.readUTF();
        System.out.println(anser);
        in.close();
        out.close();
        soket.close();
        
	}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		}

}
