package methodspack;
class StudentDetails{
	String name;
	int rollNo;
	double[] marks;
	
	public StudentDetails(String name,int rollno,double[] marks) {
		this.name=name;
		this.rollNo= rollNo;
		this.marks=marks;
		
	}
	double calculateTotal() {
		double total =0;
		for(double mark:marks) {
			total += mark;//total=total + mark;
		}
		return total;
	}
	double calculateAvg() {
		//double total = calculateTotal();
		//total/marks.length;
		return calculateTotal()/marks.length;
		
		
	}
	
	
	}
	


public class ExamResult {
	

	public static void main(String[] args) {
		

	}

}
