package OOPS;

public class MultiLevel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Son s=new Son();
		s.Senior();
		s.Elder();
		s.Great();		
	}
}

class Grandfather
{
	public void Senior()
	{
		System.out.println("@");
		
	}
	public void Great()
	{
		System.out.println("#");
	}
}
class Father extends Grandfather
{
	public void Elder()
	{
		System.out.println("*");
	}
}

class Son extends Father
{
	{
		System.out.println("-");
	}


}