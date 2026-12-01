package Sceanriobased;

public class Whileloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        //A user has 3 attempts to enter the correct ATM pin.
		//If the pin is correct,access is granted,otherwise the user gets another attempt.
		
Whileloop sc=new Whileloop();
		
		int Pin=1234;
		int attempts=0;
		
		while(attempts<3)
		{
			System.out.println("Enter ATM pin:");
			
			
			
			if (Pin==1234)
			{
				System.out.println("Login successful");
				break;
			}
			else
			{ System.out.println("Wrong PIN");
			}
			attempts++;
		}
		 if (attempts==3)
		 {
			 System.out.println("ATM access blocked");
			 
		 }
	}

}
