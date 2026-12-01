package Exception_Handling;

public class TrywithResource {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		try(School S=new School())//try with resource
				{
					
				}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
				
	}

}

class School implements AutoCloseable
{
	public void close() throws Exception{
		
		System.out.println("School Is closed");
	}
}
