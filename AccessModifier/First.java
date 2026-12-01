package AccessModifier;

public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Bank b=new Bank();
		b.display();
	}

}
class Bank
{
  protected	void display()
	{
		System.out.println("*******");
	}
}
