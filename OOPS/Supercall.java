package OOPS;

public class Supercall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Division d=new Division();
		
	}

}

class Student1
{
	public Student1()
	{
		System.out.println("Parent class constructor");
	}
}

class Division extends Student1
{
	public Division()
	{
		super();
		System.out.println("Child class constructor");
	}
}