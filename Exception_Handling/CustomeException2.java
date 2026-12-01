package Exception_Handling;

public class CustomeException2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int age =50;
		
		try
		{
		
		 if (age>=15&& age<=30)
		 {
			 throw new InvalidException("Invalid age");
		 }
		 else if(age>=21&& age<=50)
			 
		 {
			 throw new DemoException("Again INVALID age");
		 }
		 else
		 {
			 System.out.println(10/0);
			 
			 System.out.println("Please Vote");
		 }
		 
		}
		
		catch(InvalidException ex)
		{
			ex.printStackTrace();
		}
		catch(DemoException ex)
		{
			ex.printStackTrace();
			
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		
		System.out.println("The END");
		
		
	}

}



class InvalidException extends Exception

{
	public InvalidException(String message)
	{
		super(message);
	}
	
}
class DemoException extends Exception
{
	public DemoException(String message)
	{
		super(message);
	}
}