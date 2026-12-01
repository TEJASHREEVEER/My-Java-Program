package Practise;

public class Second_Largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub



		  int arr[]= {90,87,56,53,23,10,53,45,97};
		  
		  int largest=0;
		  int slargest=0;
		  
		  for(int i=0;i<arr.length;i++)
		  {
		   if(arr[i]>largest)
		   {
		       slargest=largest;
		    largest=arr[i];
		   }
		   if(arr[i]!=largest&&arr[i]>slargest)
		   {
		    slargest=arr[i];
		   }
		  }
		  System.out.println("first largest"+largest);
		  System.out.println("first largest"+slargest);

		 }

		
	}


