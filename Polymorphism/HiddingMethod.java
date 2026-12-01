package Polymorphism;

public class HiddingMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Animal ani=new Animal();
		//ani.Makesound();
		
		dog d=new dog();
		d.Makesound();
		
	}
	

}

class Animal
{
	void Makesound()
	{
		System.out.println("The animal makes sound");
	}
}
class dog extends Animal
{
	@Override
	
	void Makesound()
	{
		System.out.println("The dog barks bow bow");
	}
}

