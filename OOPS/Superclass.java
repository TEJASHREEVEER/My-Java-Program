package OOPS;

public class Superclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Mango M=new Mango("MANGO");
		M.display();
		
	
	}

}

class Trees
{
	String value;
	String Name;
	public Trees(String value)
	{
		System.out.println("in parent class" +Name);
	 this.value=Name;
	}
	public void display()
	{
		System.out.println(value);
	}

}
		
	
class Mango extends Trees
{
	public Mango(String Name)
      { 
		
		super(Name);
		
		System.out.println("Fruit tree");
}
}