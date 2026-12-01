package Practice;

public class BackwardCompatibilty {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		UPI rbi=new Phonepe();
		rbi.checkbalance(5000);
		rbi.dopayment(3000);
		rbi.Transfer(2000);
	}

}

interface UPI
{
	void checkbalance(int amount);
	
	void dopayment(int amount);
	
	default public void Transfer(int amount)//to avoid backward compatibility issue at default method in interface
	{
		System.out.println("Tranferred amount is:"+amount);
		
	}
	
}

class Phonepe implements UPI
{

	@Override
	public void checkbalance(int amount){
	
		System.out.println("Balance is :"+amount);
	}

	@Override
	public void dopayment(int amount){
		System.out.println("Payment is done:"+amount);
		
	}
	
}
