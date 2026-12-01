package ARRAY;

public class Print3x3Matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[][] arr=new int[3][3];
				
				int counter=0;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<3;j++)
			{
				counter++;
				arr[i][j]=counter;
			}
		}
		for(int i=0 ;i<3;i++)
		{
			for (int j=0;j<3;j++)
				
			{
				System.out.print(arr[i][j]+" ");
			}
		
		System.out.println();
	}
	}

}
