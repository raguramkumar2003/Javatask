package BasicProgramsForInterview;
import java.util.Scanner;

public class ReverseNumber {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		int num=sc.nextInt();
		while(num!=0) {
			int rem=0;
			rem=num%10;
			int reverse=0;
			reverse=reverse*10+rem;
			num=num/10;
			
			System.out.print(reverse);
		}
		
		
	}

}
