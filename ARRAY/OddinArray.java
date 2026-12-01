package ARRAY;

public class OddinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr=new int[100];
		 
		 for(int i=0;i<arr.length;i++) 
		 {
			 arr[i]=i;//value storing
			 
		 }
			 int counter=0;
			 for(int i=0;i<100;i++)
			 {
				 if(i%2!=0)
				 {
					 counter++;
					 System.out.println(arr[i]);
				 }
			 }
			 
			 System.out.println("odd no ar :" +counter);
	}
	}


