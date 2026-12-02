package loopspack;
import java.util.Scanner;
public class Multiplication {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int start ;
		int end;
		int number;
		int product;
		
		System.out.println("Enter start number ");
		start= sc.nextInt();
		System.out.println("Enter end number");
		end = sc.nextInt();
		System.out.println("enter the multiplication number:");
		number = sc.nextInt();
		
		while(start<=end) {
			product=start*number;
			System.out.println(product);
			start+=1;
		}
			
		
		


	}

}
