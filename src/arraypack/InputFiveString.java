package arraypack;

import java.util.Scanner;

public class InputFiveString {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String[] arr;
		arr= new String[5];
		
		System.out.println("Enter 5 Names");
		for(int i=0;i<5;i++) {
			arr[i]=sc.next();
		}
		System.out.println("Array elements :");
		for(String num:arr) {
			System.out.println(num);
		}
		sc.close();
		
		

	}


	

}
