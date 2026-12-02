package arraypack;
import java.util.Scanner;
public class InputFiveInt {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr;
		arr= new int[5];
		
		System.out.println("Enter 5 values");
		for(int i=0;i<5;i++) {
			arr[i]=sc.nextInt();
		}
		System.out.println("Array elements :");
		for(int num:arr) {
			System.out.println(num);
		}
		sc.close();
		
		

	}

}
