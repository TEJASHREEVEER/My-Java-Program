package OOPS;

public class Hirerchical {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Prince1 p=new Prince1();
      p.ONE();
      p.TWO();
      
      p p1 = new p();
      p1.ONE();
      p1.Three();
      p1.run();
	}

}

class King
{
	public void ONE()
	{
		System.out.println("A");
	}
}
 class Prince1 extends King
 {
	 public void TWO()
	 {
		 System.out.println("B");
	 }
 }
 class Prince2 extends King
 {
	 public void Three()
	 {
		 System.out.println("C");
	 }
 }
 class p extends Prince2
 {
	 public void run()
	 {
		 System.out.println("RUN");
	 }
 }