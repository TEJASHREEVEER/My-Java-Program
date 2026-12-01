package Polymorphism;

public class Finaloverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Son1 S=new Son1();
		S.Farming();
		S.Farming(2);
		
		
		
	}

}

class Father1
{
	final public static void Farming()
	{
		System.out.println("Traditional");
	}
}
class Son1 extends Father1
{
	public static void Farming(int j)
	{
		for(int i=1;i<=100;i++)
			
			System.out.println(i);
	}
}
class grandson extends Son1
{
	public static void farming(int j)
	
	{
		System.out.println("java");
	}
}

