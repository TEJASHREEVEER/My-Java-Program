package Polymorphism;

public class New {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  SuperClass obj = new SubClass();

	        // 1. Overriding Demo (Runtime looks at the actual object: SubClass)
	        obj.printInstance(); // Outputs: Child Instance Method

	        // 2. Hiding Demo (Compiler looks at reference type: SuperClass)
	        obj.printStatic();   // Outputs: Parent Static Method
	}

}
class SuperClass {
    // Instance method (Eligible for Overriding)
    public void printInstance() {
        System.out.println("Parent Instance Method");
    }

    // Static method (Eligible for Hiding)
    public static void printStatic() {
        System.out.println("Parent Static Method");
    }
}

class SubClass extends SuperClass {
    // OVERRIDING: Replaces parent instance behavior
    @Override
    public void printInstance() {
        System.out.println("Child Instance Method");
    }

    // HIDING: Hides parent static reference
    // @Override // <-- Un-commenting this line would cause a compiler error!
    public static void printStatic() {
        System.out.println("Child Static Method");
    }
}
