package Polymorphism;

public class Methodhidding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Daughter.cooking();
		//Mother.cooking();
		
	}

}

class Mother
{
	public static void cooking()
	{
		System.out.println("Traditional");
	}
}
class Daughter 
{
	public static void cooking()
	{
		System.out.println("Modern");
	}
}