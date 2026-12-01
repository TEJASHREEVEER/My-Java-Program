package Abstraction;

public class Second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	UPI u1=new PhonePe();
			u1.Checkpayment();
			u1.dopayment();
			
			UPI u2=new Paytm();
			u2.Checkpayment();
			u2.dopayment();
			
			UPI u3=new Googlepay();
			u3.Checkpayment();
			u3.dopayment();
	
	}

}
abstract class UPI
{
	abstract public void Checkpayment();
	abstract public void dopayment();
	 public UPI()
	 {
		 System.out.println("ttttt");
	 }
}

 class PhonePe extends UPI
 {
	 public void Checkpayment() 
	 {
		 System.out.println("123");
	}
	 public void dopayment() 
	 {
		 System.out.println("456");
	}
 }
 
 class Paytm extends UPI
 {
	 public void Checkpayment() 
	 {
		 System.out.println("////");
	}
		public void dopayment() 
		{
			System.out.println("@@@@@");
		}
 }
 
 class Googlepay extends UPI
 {
	 public void Checkpayment() 
	 {
		 System.out.println("ABC");
	}
		public void dopayment() 
		{
			System.out.println("XYZ");
		}
 }

 