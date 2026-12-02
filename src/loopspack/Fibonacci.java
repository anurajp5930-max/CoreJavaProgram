package loopspack;
import java.util.Scanner;
public class Fibonacci {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a =0;
		int b =1;
		int in;
		System.out.println("How many terms");
		in=sc.nextInt();
		for(int  i =0;i<=in;i++) {
			System.out.println(a+"");
			int c=a+b;
			a=b;
			b=c;
		}
		
		
		
		

	}

}
