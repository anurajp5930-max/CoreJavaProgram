package arraypack;

public class ArrayPrigramOne {

	public static void main(String[] args) {
		int[] array = {23,5,78,0,-2,4,-12,73,0,-89,-34};
		int pcount=0;
		int ncount=0;
		int zcount=0;
		
		for(int i=0;i<array.length;i++) {
			if(array[i]<0) {
				ncount++;
			}else if(array[i]>0) {
				pcount++;
				
			}else {
				zcount++;
			}
		}
		System.out.println("count of Negative number :"+ncount);
		System.out.println("count of Positive number :"+pcount);
		System.out.println("count of zero  :"+zcount);
		
		
		
		

	}

}
