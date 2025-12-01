package lesson9;

import java.io.*;

public class Main {

    public static void main(String[] args) {
        Person p = new Person(1, "dan", 5);
        
        try {
         	ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream("personFile"))); 
            oos.writeObject(p);
            oos.close();
         	ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("personFile")));
         	
			Person p2= (Person)ois.readObject();
			 oos.close();
			System.out.println("id: "+p2.id+" name: "+ p2.name +" age: "+ p2.age);
			
			
           
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
}