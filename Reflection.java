package lesson14;

import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;

public class Reflection(List <T> list, String fileName ) {

	try {
		
		DataOutputStream myFile=DataOutputStream(FileOutputStream(fileName));
		for(Object obj : Collection)
		{
			class <?> clazz = obj.getClass();
			 Field field= clazz.getDeclaredFields();
			 myFile.writeBytes(field);
			 
		     
		
		
		
		
		
		}
			
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	

}
