package operatorspack;

public class ConditionalOperatorDemo {

	public static void main(String[] args) {
	    int num;
	    String result;
	    boolean resultOne;
	    int resultTwo;
	    
	    num = 10;
	    
	    result = (num == 1) ? "value of num is 1" : "value of num is not 1";
	    System.out.println("value of result is: " + result);
	    
	    resultOne = (num == 10) ? true : false;
	    System.out.println("value of result is: " + resultOne);
	    
	    resultTwo = 10 > 20 ? 
	    		              (10 > 30 ? 10 : 30)
	    		            : (20 > 30 ? 20: 30);
	    System.out.println("result of ternory operator " +(resultTwo));	

	}

}
