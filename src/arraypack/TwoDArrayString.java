package arraypack;

public class TwoDArrayString {

	public static void main(String[] args) {
		
		String[][] names= {{"B","A","D","R"},{"Bini","Arun","Devu","Rukku"}};
		for(String[]row:names) {
			for(String cols:row) {
				System.out.println(cols+"\t");
			}
		}
		System.out.println();
	}

}
