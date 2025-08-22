package BasicProgramsForInterview;

import java.util.*;

public class FibonacciSeries {
	public static void main(String[] args) {
	Scanner sc=new Scanner (System.in);
	int a=sc.nextInt();
	int num1=0;
	int num2=1;
	while(num1<a) {
		int num3=num1+num2;
		num1=num2;
		num2=num3;
		System.out.println(num1);
				
	}

}
}
