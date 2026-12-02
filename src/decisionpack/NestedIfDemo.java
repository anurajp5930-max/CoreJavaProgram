package decisionpack;

import java.util.Scanner;

public class NestedIfDemo {
    
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int username;
		int password;
		int otp;
		
		int usname=123;
		int pswd=456;
		int op=89;
		
		System.out.println("Enter you name");
		username=sc.nextInt();
		System.out.println("Enter you password");
		password=sc.nextInt();
		if(username == usname && password == pswd){
			System.out.println("Enter otp");
		    otp = sc.nextInt();
		    if(otp == op){
			System.out.println("otp match");
			System.out.println("Login successful");
		    }else {
		    	System.out.println("Otp mismatch");
		    }
		    	
			
		    }else {
		    	System.out.println("Username and password not match");
			 
		}
		
			sc.close();

	}

}
