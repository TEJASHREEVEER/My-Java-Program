package Practise;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	String s="My Name is Tejashree";
	String[] arr=s.split(" ");
	
	for(int i=0; i<arr.length;i++)
		
	{ 
		String s2=arr[i];
		for(int j=s2.length()-1;j>=0;j--)
		{
			System.out.print(s2.charAt(j)+"");
		}
		System.out.print(" ");
	}
	}
	
			
			
	
	}


