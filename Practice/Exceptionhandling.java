package Practice;

public class Exceptionhandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int age=7;
		try {
			
		if (age<18)
		{
		       throw new Exception("Not eligible to vote");
		}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		
		{
			System.out.println("Try later");

	}

}
}
