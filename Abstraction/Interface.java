package Abstraction;

public class Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		I_Animal ani=new Lion();
		ani.eat();
		ani.run();
	}

}

interface I_Animal
{
	public abstract void run();
	public abstract void eat();
}

class Lion implements I_Animal
{
	public void run() 
	{
		System.out.println("Lion is running");
	}
	public void eat() 
	{
		System.out.println("Lion is eating");
	}
}