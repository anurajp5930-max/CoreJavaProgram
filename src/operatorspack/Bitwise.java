package operatorspack;

public class Bitwise {

	public static void main(String[] args) {
		
        int  numOne = 12;
        int numTwo = 25;
        
        // bitwise and between 12 and 25
        System.out.println(Integer.toBinaryString(numOne)+" & | ^ "+Integer.toBinaryString(numTwo));
        System.out.println(numOne & numTwo); // prints 8
        //bitwise or between 12 and 25
        System.out.println(numOne | numTwo);// prints 29
        // bitwise xor between 12 and 25
        System.out.println(numOne ^ numTwo);//prints 21
	}

}
