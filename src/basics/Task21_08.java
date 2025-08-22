
package basics;
import java.util.Scanner;

public class Task21_08 {

	public static void main(String[] args) {
		System.out.println("enter the number:");
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		if(a>0) 
			System.out.println("it is positive");
		
		else 
			System .out.println("it is neagtive number");
		
		
		//leap year..
		System.out.println("enter the yerar : ");
			int year=sc.nextInt();
			if((year % 4== 0 && year % 100 !=0) || (year %400==0)  ) 
				System.out.println("this year is leap year");
			else 
				System.out.println("this year is not a leap year");
			
			
			
			//odd or even
			if(a%2 ==0 )
				System.out.println("this is odd number ");
			else
				System.out.println("this is even number");
			
			//primenumber
			
			System.out.println("enter the number for prime number");
			int primenumber =sc.nextInt();
			if(primenumber ==2) {
				System.out.println("the numbe is 2");
			}
			else if(primenumber %2==0) {
				System.out.println("this is not a prime number");
			}
			
			
			
			
			
		//print 10 to 1
				int num=10;
				System.out.println(num);
				num--;
				System.out.println(num);
				num--;
				System.out.println(num);
				num--;
				System.out.println(num);
				num--;
				System.out.println(num);
				num--;
				System.out.println(num);
				num--;
				System.out.println(num);
				num--;
				System.out.println(num);
				num--;
				System.out.println(num);
				num--;
				System.out.println(num);
				num--;
				System.out.println(num);
			
			
		

	}

}
