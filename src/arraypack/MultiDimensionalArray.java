package arraypack;

public class MultiDimensionalArray {

	public static void main(String[] args) {
		String[][]names= {
				{"mr.","mrs.","ms."},
				{"arun","priya"}
		};
		System.out.println(names[0][0] + names[1][0]);
		System.out.println(names[0][1] + names[1][1]);
		System.out.println(names[0][2] + names[1][1]);
		
		
		for(int r =0;r<1;r++) {
			for(int c=0;c<2;c++) {
				System.out.print(names[r][c]+" ");
			}
			System.out.println();
		}

	}

}
