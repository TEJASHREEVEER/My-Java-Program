package Exception_Handling;

public class CompileTimeException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int age=17;
		try {
		
		if (age<18)
		{
			throw new Exception("Not eligible");
		}
	}
	catch(Exception ex)
	{
		ex.printStackTrace();
	}
	
		System.out.println("The END");
	}
	}


