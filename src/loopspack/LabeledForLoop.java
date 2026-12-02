package loopspack;

public class LabeledForLoop {

	public static void main(String[] args) {
		outerloop:
		for(int i=1;i<=3;i++) {
			System.out.println("outer loop iteration "+i);
			innerloop:
			for(int j=1;j<=3;j++) {
				System.out.println("inner loop iteration:"+j);
				
				if (j==2) {
					break innerloop;
				}
			}
		}



	}

}
