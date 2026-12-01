package Abstraction;

public class Four {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Animal ani=new Tiger();
		ani.run();
	}

}
abstract class Animal
{
	abstract public void run();//abstract method
	public Animal()
	{
		
	}
}

class Tiger extends Animal
{
	public void run()//Concrete Method/Normal Method
	{
		System.out.println("Tiger is running");
	}
}

