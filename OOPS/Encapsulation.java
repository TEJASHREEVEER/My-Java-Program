package OOPS;

public class Encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Student S=new Student();
				S.setname("Rahul", 78);
		
		System.out.println(S.getname());
	}

}

class Student
{
	private String Name;
	
	public void  setname(String Name,int Rollno)
	{
		if(Rollno==71)
		{
			this.Name=Name;
		}
			
		
		
		else
		{
			System.out.println("Invalid Rollno");
		}
	}
	
	public String getname()

{
	return this.Name;
}

}