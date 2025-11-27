
public class MyClass {

	
	public static void printCorrectDitailes(String firstName, String lastName) throws FirstNameTooShortException, LastNameTooShortException{
	
		if(firstName.length()<3)
			throw new FirstNameTooShortException();
		if (lastName.length()<3)
			throw new LastNameTooShortException();
		else 
			System.out.println(firstName +" "+ lastName);
}
 
	public static void main(String[] args) {
    	String f="malka",l="g";
        try {
        	printCorrectDitailes(f, l);
        }	
        catch(FirstNameTooShortException e) {
        	System.out.println("First name is too short");
        }
        catch(LastNameTooShortException e) {
        	System.out.println("Last name is too short");
        }
        }
        	
        
    }


