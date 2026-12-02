package loopspack;
import java.util.Scanner;
public class Calculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int choice;
		int numOne;
		int numTwo;
		char option;
		
		do {
			System.out.println("1.Addition");
			System.out.println("2.multipllication");
			System.out.println("3.subtraction");
			System.out.println("4.division");
			System.out.println("5.exit");
			choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Enter number 1");
				numOne=sc.nextInt();
				System.out.println("Enter number 2");
				numTwo=sc.nextInt();
				System.out.println("Addition = "+(numOne+numTwo));
				break;
			case 2:
				System.out.println("Enter number 1");
				numOne=sc.nextInt();
				System.out.println("Enter number 2");
				numTwo=sc.nextInt();
				System.out.println("Multiplication = "+(numOne*numTwo));
				break;
			case 3:
				System.out.println("Enter number 1");
				numOne=sc.nextInt();
				System.out.println("Enter number 2");
				numTwo=sc.nextInt();
				System.out.println("Sbtraction = "+(numOne-numTwo));
				break;
			case 4:
				System.out.println("Enter number 1");
				numOne=sc.nextInt();
				System.out.println("Enter number 2");
				numTwo=sc.nextInt();
				System.out.println("Diviison = "+(numOne/numTwo));
				break;
			case 5:
				System.out.println("see youu");
				System.exit(0);
		    default:
		    	System.out.println("invalid option");
				
				
			
			}
			System.out.println("do you want to continue (Y/N)");
			option=sc.next().charAt(0);
			if(option =='n' || option == 'N') 
			break;
				
			
		}while(true);
		



	}

}
