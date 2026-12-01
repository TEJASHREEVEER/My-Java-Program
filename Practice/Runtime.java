package Practice;

public class Runtime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1, 2, 3, 4, 5, 6 };

		try {
			System.out.println(arr[8]);
			{

				throw new RuntimeException("out of bound array");
			}
		}

		catch (RuntimeException ex) {
			ex.printStackTrace();
		}

		System.out.println("The END");

	}

}
