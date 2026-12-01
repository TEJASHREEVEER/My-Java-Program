package Practice;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


	  int num=7;
	  Boolean flag=true;
	  for(int i=2;i<num;i++)
	  {
		  if(num%i==0)
		  {
			  flag=false;
		  }
	  }
	 
	  if(flag==true)
	  {
	   System.out.println("Prime");
		 
	  }
	  else
		  
	  {
		
	 
		  System.out.println("Composite");
	  }
	  
		  
	}


}
