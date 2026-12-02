package operatorspack;

public class ShiftOperators {

	public static void main(String[] args) {
		
		 int result;
		 int num =5;
		 System.out.println("Binary of "+num+" = "+Integer.toBinaryString(num));
		 
		 result= num >> 3;
		 System.out.println("right shift : "+num+">>3 => "+result);//5/8
		 System.out.println("Binary of "+result+" = " + Integer.toBinaryString(result));
		 
		 result=num << 3;
		 System.out.println("left shift : "+num+"<< 3 => "+result); // 5*8
		 System.out.println("Binary of  "+result+" = "+ Integer.toBinaryString(result));
		 
		 
	}

}