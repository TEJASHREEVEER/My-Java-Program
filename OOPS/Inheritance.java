package OOPS;

public class Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Pune c=new Pune();
		c.Metro();
		c.Rural();
	}

}

class City
{
	public void Metro()
	{
		System.out.println("Metrocity");
	}
}

class Pune extends City
{
	public void Rural()
	{
		System.out.println("Ruralcity");
	}
}