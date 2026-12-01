package Practice;

public class Hashcode1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Car c1=new Car("swift");
        Car c2=new Car("swift");
        
        System.out.println("Hashcode of car c1 :" +c1.hashCode());
        System.out.println("Hashcode of car c2 :" +c2.hashCode());
        
		Integer num1=500;
		Integer num2=500;
		
		System.out.println("Hashcode of num1 :"+num1.hashCode());
		System.out.println(("Hashcode of num2 :"+num2.hashCode()));
		
	}

}

class Car

{
	
	String model;
	
	Car(String model)
	{
	
	this.model=model;
	
	
	}
}