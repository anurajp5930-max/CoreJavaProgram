package training;
import java.util.Scanner;
public class AtmDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int choice;
		int balance = 6788;
		
		do {
			System.out.println("=====Cash provider====");
			System.out.println("1.check name");
			System.out.println("2.balance");
			System.out.println("3.exit");
			System.out.println("Enter number");
			choice = sc.nextInt();
			
			switch(choice){
			case 1:
				System.out.println("you");
				break;
			case 2:
				System.out.println("your current balance is "+balance);
				break;
			case 3:
				System.out.println("see youuu");
				System.exit(0);
			default:
				System.out.println("wrong enrty");
			}
				
			
				
			
		}while(true);


	}

}
