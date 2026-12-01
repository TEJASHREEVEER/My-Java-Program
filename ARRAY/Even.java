package ARRAY;

public class Even {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr=new int[100];
		
		for(int i=0;i<100;i++)
		{
			arr[i]=i;
		}
		
		int counter=0;
		for(int i=0;i<100;i++)
		{
			if(arr[i]%2==0)
			{
				counter++;
				System.out.println(arr[i]);
			}
		}
	}

}
