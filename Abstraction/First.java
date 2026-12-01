package Abstraction;

public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Father f1=new Son();
		f1.Farming();
		f1.Irrigation();
		f1.Seeding();
	}

}

abstract class Father
{
	abstract public void Farming();
	abstract public void Irrigation();
	
	 public void Seeding()
	 {
 }


//class Daughter extends Father
//{
	//public void Farming() 
	
	//public void Irrigation() 
	
//}
}

class Son extends Father
{
	public void Farming()
	{
		System.out.println("Son is doing farming");
	}
	public void Irrigation()
	{
		System.out.println("Irrigation is good");
	}
	 public void Seeding()
	 {
		 System.out.println("*****");
 }
	 
}



