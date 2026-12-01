package Abstraction;

public class Interface1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Aaba aaba=new Mulga();
		
		Aai aai=new Mulga();
		
		aaba.read();
		aai.read();
		aai.cooking();
	}

}

interface Aaba
{
	 void read();//method is by default public and abstract
}

interface Aai
{
	 void read();
	 void cooking();
	
}
class Mulga implements Aaba,Aai ///backward compatibilty
{
	public void read()
	{
		System.out.println("Reading");
	}
	public void cooking()
	{
		System.out.println("Cooking");
	}
}