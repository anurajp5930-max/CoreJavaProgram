package arraypack;

public class PrimeOfArray {

	public static void main(String[] args) {
		int[] arr= {3,67,90,7,12,4,6,44,77,8,10};
		boolean prime=true;
		
		for(int i=0;i<arr.length;i++) {
			prime=true;
			for(int j=2;j<arr[i];j++) {
				if(arr[i]%j==0) {
					prime=false;
						break;
					
				}
					
				}
			if(prime) {
				System.out.println(arr[i]);
			 
				
			}
		
		

	}

 }
}

