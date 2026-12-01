package Polymorphism;

public class Methodoverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		///Son s=new Son();
		//s.farming();
		
		Father F=new Father();
		F.farming();
	}

}

class Father
{
	public  void farming()
	{
		System.out.println("Traditional Techiniques");
	}
}

class Son extends Father
{
	public  void farming()
	{
		for(int i=0;i<=100;i++)
			System.out.println(i);
			
	}
}