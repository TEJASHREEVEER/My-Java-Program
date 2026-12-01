package ObjectClass;

public class ToString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Demo d = new Test1();
		String s = d.toString();
		System.out.println(s);

	}

}

interface Demo {

	void Show();

}

class Test1 implements Demo {
	public void Show() {
		System.out.println("Hello");

	}

	public String toString()

	{
		return "Pune";
	}

}
