package DynamicMethodDispatched;

public class ani {

	public static void main(String[] args) {


		animal ani= new tigar();
		ani.run();
	}

}
class animal
{
	public void run()
	{
		System.out.println("run animal");
	}
}
class tigar extends animal
{
	public void run()
	{
		System.out.println("run tigar");
	}
}