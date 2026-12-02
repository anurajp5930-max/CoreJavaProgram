package arraypack;
import java.util.Scanner;
public class DisplayValues {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[]array;
		int size;
		
		System.out.println("enter size of array");
		size=sc.nextInt();
	    array = new int[size];
		System.out.println("enter values of array");
	
		for(int index =0;index<size;index++) {
			array[index]= sc.nextInt();
			
		}
		System.out.println("array");
		for(int index =0;index<size;index++) {
			System.out.println(array[index]);
			
		}
		 
			
		
			
		
	
		
		
		
				
		



	}

}
