package Exception_Handling;

public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		System.out.println("Hello");
		System.out.println("Good Morning");
		try {
			System.out.println(10/0);
		}
		catch(ArithmeticException ex)
		{
			ex.printStackTrace();//shows the exception error
			
		}
		
		System.out.println("Pune");

	}

}

