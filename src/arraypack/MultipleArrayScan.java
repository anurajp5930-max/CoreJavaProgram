package arraypack;
import java.util.Scanner;
public class MultipleArrayScan {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	    int[][] arr;
	    int size;
	    int column;
	    
	    System.out.println("Enter Row size  array");
	    size=sc.nextInt();
	    System.out.println("Enter column size");
	    column=sc.nextInt();
	    
	    arr = new int[size][column];
	    System.out.println("Enter array elements");
	    for(int r=0;r<size;r++) {
	    	for(int c=0;c<column;c++) {
	    		arr[r][c]=sc.nextInt();
	    	}
	    }
	     System.out.println("The array elements");
	     for(int r=0;r<size;r++) {
		    	for(int c=0;c<column;c++) {
		    		System.out.print(arr[r][c]+" ");
		    	}
		    	System.out.println();
	    
		

	 }
	}
}
