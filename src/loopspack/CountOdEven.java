package loopspack;

public class CountOdEven {

	public static void main(String[] args) {
		int evencount = 0;
		int oddcount = 0;

		for (int i = 1; i <= 25; i++) {
			if (i % 2 == 0) {
				evencount++;

			} else {
				oddcount++;
			}

		}
		System.out.println("count of even number "+evencount);
		System.out.println("count of odd number "+oddcount);
	}

}
