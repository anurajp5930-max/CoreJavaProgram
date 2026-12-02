package loopspack;

public class Reverse {

	public static void main(String[] args) {
		int num = 5432;
		int rev =0;
		
		while(num != 0) {
			int digit = num % 10;//5432 % 10 =543.2 = 2
			rev       = rev*10+digit;
			num       =num/10;
			
		}
		System.out.println("Reverse = "+rev);



	}

}
//while num !=0 true digit=5432%10=2(543.2 we get reminder 2)
              //     rev=0*10+2=2
             //   num = 5432/10=543
// while 543 !=0true digit=543%10=3(54.3 we get remainder 3)
             //rev =2*10+3=23
			//num=543/10=54