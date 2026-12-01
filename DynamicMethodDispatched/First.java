package DynamicMethodDispatched;

public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	 Training T= new USS();
	 T.Students();//Compile time shows parent  class output
	 //Run time displays Students class output.

}
}
class Training 
{
	public void Students()
	{
		System.out.println("Students should get placed ");
	}
}
class USS extends Training
{
	public void Students()
	{
		System.out.println("Students should get placed in MNC");
	}
}


