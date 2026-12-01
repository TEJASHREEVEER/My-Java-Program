package Polymorphism;

public class Tree {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Tree1 T=new Tree1 ();
		T.Plant(1, 2);
	
		
	}	

}
class Tree1
{
	public void Plant(int i)
	
	{
		System.out.println("Banana");
	
	}
	public void Plant (int i,int j)
	{
		System.out.println("Mango");
	}
	
	public void Plant(int i,int j,int k)
	{
		System.out.println("Apple");
	}
	
}


		
			
		
