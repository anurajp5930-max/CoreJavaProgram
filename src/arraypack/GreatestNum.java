package arraypack;
import java.util.Scanner;
public class GreatestNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr;
		int len;
		
		System.out.println("Enter size of an array");
		len=sc.nextInt();
		arr=new int[len];
		System.out.println("Enter values");
		for(int i=0;i<len;i++) {
		arr[i]=sc.nextInt();
		
		}
		int largest=arr[0];
		System.out.println("Greatest Number");
		for(int i=0; i<len;i++) {
		if(arr[i]>largest) {
			largest=arr[i];
		 }
		}
		System.out.println(largest);
		

	}

  }

