package arraypack;

public class TwoDArray {

	public static void main(String[] args) {
		int[][] twoDArray= {{1,2,3},{4,5,6},{7,8,9}};
		
		
		for(int[]rowValue:twoDArray) {
			for(int colValue:rowValue) {
				System.out.println(colValue+"\t");
			}
			System.out.println();
		}
		
		

	}

}
