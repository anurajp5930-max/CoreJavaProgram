package loopspack;
import java.util.Scanner;
public class PrimeNumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int value;
		boolean prime=true;
		
		System.out.println("Enter a positive number");
		value=sc.nextInt();
		for(int i = 2;i<value;i++) {
			if(value%i==0) {
				prime=false;
				break;
				
			}
			
		}
		if(prime) {
			System.out.println("Prime number");
	     }else {
	    	 System.out.println("Not prime number");
	     }
		
		
		
		

	}

}
