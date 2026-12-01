package Exception_Handling;

public class CustomExpection3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			
		
		int[] arr= {1,2,3,4,5,6};
		System.out.println(arr[8]);
		
		int result =10/0;
		
	

}

	catch(ArrayIndexOutOfBoundsException|ArithmeticException ex)
{
	ex.printStackTrace();
	System.out.println("Operation failed  " + ex.getMessage());
}


}
}