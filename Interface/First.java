package Interface;

public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		UPI i1=new Phonepe();
		UPI i2=new Paytm();
		
		i1.Makepayment();
		i1.Showbalance();
		i1.History();
		
		i2.Makepayment();
		i2.Showbalance();
		i2.History();
	}

}
interface UPI
{
	void Makepayment();
	void Showbalance();
	
	
	default public void History()//to avoid backward compatibilty issue use default method in interface.
	{
		System.out.println("History is shown");
	}
}

class Phonepe implements UPI
{

	@Override
	public void Makepayment() 
	{
		System.out.println("payment is done");
		
	}

	@Override
	public void Showbalance() 
	{
		System.out.println("Balance is shown");
		
	}
	
}
class Paytm implements UPI
{

	@Override
	public void Makepayment() 
		{
	System.out.println("2000");
		}
		
	

	@Override
	public void Showbalance()
	{
		System.out.println("5000");
		
	}
	
}