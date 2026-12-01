package Interface;

public class Markerclass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		City P=new City()
				{
			public void Pune()
			{
				System.out.println("City is Pune");
			}
				};
				P.Pune();		
		
	}

}
//marker class-no methods in interface
interface City
{
	
		
}
