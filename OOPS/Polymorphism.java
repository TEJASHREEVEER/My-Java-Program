package OOPS;

public class Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Parent p=new Child();
		p.Green();
		p.Red();
		
	}

}

class Parent
{
	public void Green()
	{
		System.out.println("Green");
	}
	public void Red()
	{
		System.out.println("Red");
	}
}

class Child extends Parent
{
	public void Yellow()
	{
		System.out.println("Yellow");
	}
}