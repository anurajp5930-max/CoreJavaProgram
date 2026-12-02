package arraypack;
import java.util.Scanner;
public class EvenNumOfArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] array;
		int size;
		
		System.out.println("Enter array size");
		size=sc.nextInt();
		array=new int[size];
		System.out.println("Enter values of array");
		for(int index=0;index<size;index++) {
		   array[index]=sc.nextInt();

	} 
		System.out.println("Even numbers");
		for(int index=0;index<size;index++) {
			if(array[index]%2==0) {
				System.out.println(array[index]);
			}
		}

}
}