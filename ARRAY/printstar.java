package ARRAY;

public class printstar {

	public static void main(String[] args) {


		String s="AAAABBBBCCCVVVDDBBBAABBBBBBB";
		
		for(int i=0;i<s.length();i++)
         {
	
			if(s.charAt(i)=='B')
			{
				System.out.print('*');
			}
			else
			{
				System.out.print(s.charAt(i));
			}
}
	}

}
