package methodspack;

public class MethodsDemo {
	// user defined default method without return type
	void show() {
		System.out.println("inside show method");
	}
	
	
		// user defined default method with return type	
	String Display() {
		System.out.println("Display using print");
	  
		return "Inside display method";
	}
	// user defined parameterized method without return type
	void add(int a,int b,int c) {
		int sum =a +b +c;
		System.out.println("sum= "+sum);
	}
	// user defined parameterized method with return type
	double sum(int a,int b) {
		int sum = a + b;
		return sum;
	}
	
	public static void main(String[] args) {
		MethodsDemo demo=new MethodsDemo();
		demo.show();
		System.out.println(demo.Display());
		demo.add(100, 20, 10);
		demo.sum(120, 45);
		
		

	}

}
