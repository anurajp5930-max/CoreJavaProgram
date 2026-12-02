package loopspack;
import java.util.Scanner;
public class AtmDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int choice;
		int balance = 10000;
		
		do {
			System.out.println("======ATM MENU====");
			System.out.println("1 : check balance");
			System.out.println("2 : withdraw");
			System.out.println("3 : Exit");
			System.out.println("Enter your choice...");
			choice = sc.nextInt();
			
			switch (choice) {
			case 1:
				System.out.println("Balance = " + balance);
				break;
			case 2:
				System.out.println("Enter amount to withdraw ");
			    int amount = sc.nextInt();
			    balance -= amount;
			    System.out.println("Remaining balance = " + balance);
			    break;
			case 3:
				System.out.println("Thank you !!!");
				System.exit(0);
				
			default:
				System.out.println("Invalid option");
			}
				
             

		}while(true);
			
		 
					
	}

}
