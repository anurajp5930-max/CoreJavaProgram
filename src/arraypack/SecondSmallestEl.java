package arraypack;

public class SecondSmallestEl {

	public static void main(String[] args) {
		int[] arr= {3,67,90,7,12,4,6,44,77,8,10};
		
		
		for(int i=0;i<arr.length;i++) {
			for(int j =i+1; j<arr.length;j++) {
				
				if(arr[i]>arr[j]) {
					int temp = arr[i];
					arr[i]= arr[j];
					arr[j]=temp;
				}
				
				
			}
			System.out.println("Second smallest number = "+arr[1]);
			
		}
		

	}

}
