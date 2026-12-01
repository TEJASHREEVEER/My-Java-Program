package Polymorphism;

public class Static {

	public static void main(String[] args) {
		main(1000);

		
		
	}
	
	public static void main(int i)
	{
		System.out.println("Hello from another main method");
	}
}
class Aeroplane
{
	
	public static void fly()
	{
		System.out.println("SKY");
	}
	
	public static void fly(int i)
	{
		fly(10);
	}
}
