package Exception_Handling;

public class RuntimeException1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int age=17;
		try {
		
		if (age<18)
		{
			throw new RuntimeException("Not eligible");
		}
		}
		catch(RuntimeException ex)
		{
			ex.printStackTrace();
		}
		System.out.println("The End");
	}
}
		
	


