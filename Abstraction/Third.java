package Abstraction;

public class Third {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ATM atmuser=new SBI();
		atmuser.withdraw(3000);
		atmuser.InsertCard();
	}

}
abstract class ATM
{
	abstract public void InsertCard();
	abstract public void withdraw(int amt);
}

class SBI extends ATM
{
	public void InsertCard() 
	{
		System.out.println("Card Inserted SUCCESSFULLY");
	}
	public void withdraw(int amt) 
	{
		System.out.println("SBI ATM: Dispensing Rs. :" + amt);
	}
	
	
}
class HSBC extends ATM
{
	public void InsertCard() 
	{
		System.out.println("Card Inserted SUCCESSFULLY");
	}
	public void withdraw(int amt) 
	{
		System.out.println("HSBC ATM: Dispensing Rs.:" +amt);
	}
}
