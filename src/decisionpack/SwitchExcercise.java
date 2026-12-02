package decisionpack;

import java.util.Scanner;

public class SwitchExcercise {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1;
		int num2;
		char op;
		
		System.out.println("Enter number 1");
		num1 = sc.nextInt();
		
		System.out.println("Enter number 2");
		num2 = sc.nextInt();
		
		System.out.println("Enter an operator");
		op = sc.next().charAt(0);
		
		switch(op) {
		   case '+':
			   System.out.println("Addition: "+(num1+num2));
			   break;
		   case '-':
			   System.out.println("Subtraction: "+(num1-num2));
			   break;
		   case '*':
			   System.out.println("Multiplication: "+(num1*num2));
			   break;
		   case '/':
			   System.out.println("Division: "+(num1/num2));
			   break;
		   default :
			   System.out.println("Invalid operator");
			   
		}
		sc.close();

	}

}
