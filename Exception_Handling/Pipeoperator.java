package Exception_Handling;

public class Pipeoperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int age = 50;
		try {

			if (age >= 15 && age <= 20) 
			{
				throw new InvalidException("Invalid Exception");

			}

			else

			if (age >= 25 && age < 30) 
			{
				throw new DemoException("Again invalid Exception");
			} else 
			{
				throw new NullException ("Please vote");
			}
		}

		catch (InvalidException | DemoException | NullException ex)//pipe operator

		{
			ex.printStackTrace();
		}

	}

}

class InvalidExpection extends Exception
{
	public InvalidExpection(String message) {
		super(message);
	}

}

class DemoException1 extends Exception
{
	public DemoException1(String message) {
		super(message);
	}
}
class NullException extends Exception
{
	public NullException(String message) {
		
			super(message);
		}
	}

