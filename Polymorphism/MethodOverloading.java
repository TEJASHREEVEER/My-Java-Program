package Polymorphism;

public class MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Car b1=new Car();
		b1.run(12, 10, 8);
	}

}

class Car
{
	public void run()//same method name used
	{
		System.out.println("*");
	}
	
	public void run(int i)
	{
		System.out.println("@");//same method name
		
	}
	public void run(int i,int j)//same method name
	{
		System.out.println("#");
		
	}
	public void run( int i,int j,int k)//same method name with different signature
	{
		System.out.println("$");
	}
}