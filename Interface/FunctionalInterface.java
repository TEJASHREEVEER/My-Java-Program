package Interface;

public class FunctionalInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// anonymous class
		I_run r = new I_run() {

			public void run() {
				System.out.println("run method");
			}

		};
		r.run();

	}

	interface I_run {
		void run();
		

	}
}
