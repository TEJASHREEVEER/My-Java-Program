package Practice;

public class PrimeRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int counter=0;
		for (int i=2;i<200;i++)
		{
			int num=i;
			boolean flag=true;
			
			for(int j=2;j<num;j++)
			{
				if(num%j ==0)
				{
				
				flag=false;
			}
		}
			
		 if(flag ==true)
		 {
			 counter++;
			 System.out.println("PRIME" + i);
			 
				
			}
	}
		
	
		System.out.println("count is : " + counter);
		
	}

}

