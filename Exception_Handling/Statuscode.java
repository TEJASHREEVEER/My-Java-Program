package Exception_Handling;

public class Statuscode {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	try
	{
		throw new AException ("Wrong value  "  ,500);
	}
	catch(AException ex)
	{
		
	
		System.out.println(ex.getMessage() +  "with status:"  +ex.getstatus());
	}
	
	}
	

}
class AException extends Exception
{
	int status_code;
	 public AException(String str,int code)
	 {
		 super(str);
		 this.status_code=code;
	 }
	 
	 public int getstatus()
	 {
		 return this.status_code;
	 }
}

