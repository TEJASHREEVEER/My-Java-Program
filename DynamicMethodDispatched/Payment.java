package DynamicMethodDispatched;

public class Payment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Payment1 pay=new Phonepe();
		pay.dopayment(300);
	
		Transcation t=new Transcation();
		t.history(pay);
	}
}

class Payment1
{
	public void dopayment(int amount)
	{
		System.out.println("payment done:" +amount);
	
	}
}
//phonepe is a Payment
class Phonepe extends Payment1
{
	public void dopayment(int amount)
	{
		System.out.println("payment done with phonepe :" +amount);	
	}
}
class Paytm extends Payment1
{
	public void dopayment(int amount)
	{
		System.out.println("payment done with Paytm :" +amount);	
	}
}
class Transcation
{
	public void history(Payment1 payment)
	{
		payment.dopayment(123);
	}	
}