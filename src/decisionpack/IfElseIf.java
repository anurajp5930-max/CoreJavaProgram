package decisionpack;
 
import java.util.Scanner;

 class IfElseIf {

	public static void main(String[] args) {
		int age;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age");
		age=sc.nextInt();
		if(age>=60){
			System.out.println("you are eligible to take covishield");
	    }else if(age>=40 && age<60){
	    	System.out.println("you  are eligible to take covaccine");
	    }else if(age>=18 && age<40) {
	    	System.out.println("you  are eligible to take Pfizer");
	    }else if(age>=12 && age<18) {
	    	System.out.println("you  are eligible to take Sputnik V");
	    }else {
	    	System.out.println("you are not allowed to taake vaccine");
	    }
		sc.close();


	}

}
