package training;
import java.util.Scanner;
public class AcceptNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int start;
		int end;
		int num;
		int result;
		 
		System.out.println("Enter start number");
		start=sc.nextInt();
		System.out.println("Enter end number");
		end=sc.nextInt();
		System.out.println("Enter multiplication number");
		num=sc.nextInt();
		  
				while(start<=end) {
				result = start*num;
				System.out.println(result);
				start++;
				}
				
				
		


	}

}
