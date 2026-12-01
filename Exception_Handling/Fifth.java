package Exception_Handling;

public class Fifth {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int w = 90;

		try {
			if (w > 70) {
				throw new RuntimeException("Underweight");
			}
		} 
		catch (RuntimeException ex)

		{
			ex.printStackTrace();
		}

		System.out.println("Cannot lift the weight");

	}

}
