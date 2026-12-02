package arraypack;

public class CreateTwoMatrix {

	public static void main(String[] args) {
		int[][] result=new int[2][2];
		int[][] arrayOne = {
				           {1,2},
				           {3,4}
				           
		
		};
		int[][] arrayTwo = {
				           {1,3},
				           {2,4}
				           
		};
		for(int i =0;i<2;i++) {
			for(int j=0;j<2;j++) {
				
				 result[i][j]=arrayOne[i][j] + arrayTwo[i][j];
				 System.out.print(result[i][j]+" ");
				
				
			}
			System.out.println();
		}
		
		
		
				     
				     
		
		
		

	}

}
