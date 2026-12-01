package OOPS;

public class MethodOverloading2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		School1 S1=new School1();
				S1.Teacher("Meenal");
	}

}
class School1
{
	public void Teacher()
{
		System.out.println("Meenal");
		}
	
	public void Teacher(String i)
	{
		System.out.println("Leena");
		
	}
	public void Teacher(int i)
	
	{
		System.out.println("80");
	}
	 public void Teacher(String k, String j)
	 {
		 System.out.println("Gauri");
	 }
	  public void Teacher(int j,int k)
	  {
		  System.out.println("70");
		
	}
	
}
