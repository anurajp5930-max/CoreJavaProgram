package arraypack;

public class EnhancedForLoop {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4};
		
		for(int num:arr) {
			//System.out.println(num);
			num=5;//this change only local variable num,not the array element
			System.out.println(num);
		}
		for(int i=0;i<4;i++) {
			System.out.println(arr[i]);
		}

	}

}
