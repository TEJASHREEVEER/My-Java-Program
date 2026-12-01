package OOPS;

public class Thiscall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		School s=new School();
	}

}

class School
{
	
	public School()
	{
		
			this(10);
			
		System.out.println("A");
			}
	public School(int i)
	{
	
		this(10,"Rahul");
		
		System.out.println("B");
	}
	 public School(int i ,String j)
	 {
		 this(10,20,30,40);
		 System.out.println("C");
	 }
	 public School(int i,int j,int k,int l)
	 {
		 System.out.println("D");
	 }
	 
	
}