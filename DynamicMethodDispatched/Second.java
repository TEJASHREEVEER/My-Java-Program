package DynamicMethodDispatched;

public class Second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		School sc=new Podar();
		sc.takeadmission();
	}
}

class School
{
	public void takeadmission()
	{
		System.out.println("Take admission");
	}
}
class Podar extends School
{
	public void takeadmission()
	{
		System.out.println("Take admission at Podar");
	}
}