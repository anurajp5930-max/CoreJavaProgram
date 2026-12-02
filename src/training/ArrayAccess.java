package training;

public class ArrayAccess {

	public static void main(String[] args) {
		int [] marks = {1,2,3,4,5};
		
		for(int i =0;i<marks.length;i++) {
			System.out.println("index "+i);
		}
			for(int mark : marks) {
				System.out.println(mark);
			}
		
	}

}
