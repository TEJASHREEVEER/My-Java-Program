package Polymorphism;

public class Difference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Parent c=new Child();
		c.Instance();
		
		Parent.Static();
	}

}

class Parent 
{
	public void Instance()
	{
		System.out.println("1");
	}
	
	public static void Static()
	{
		System.out.println("2");
	}
}

class Child extends Parent
{
	
	
	 public void Instance()
	 {
		 System.out.println("3");
		 
	 }
	 public static void Static()
	 {
		 System.out.println("4");
	 }
}