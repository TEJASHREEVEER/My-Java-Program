package OOPS;

public class Super {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Pune1 p=new Pune1(10);
		
		

	}

}

class City1
{
	public City1(int i)
	{
		System.out.println("B");
	}
}

 class Pune1 extends City1
 {
	 public Pune1(int i)
	 {  
		 super(i);

	 }
 }