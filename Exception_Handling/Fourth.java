package Exception_Handling;

public class Fourth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	int[] arr= {10,20,30,45,78,96};
	try {
		System.out.println(arr[8]);
				{
		throw new Exception("Array out of bond");
	}
	}
	catch(Exception ex)
	{
		ex.printStackTrace();
	}
	
	System.out.println("End");
	
	
	}
	
	

}


