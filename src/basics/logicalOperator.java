package basics;
import java.util.Scanner;
public class logicalOperator {
	
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number 1 : ");
		int x=sc.nextInt();
		System.out.println("enter the number 2 : ");
		int y=sc.nextInt();
		
		System.out.println(x>y);
		System.out.println(x<y);
		System.out.println(x==y);
		System.out.println(x!=y);
		System.out.println(x>=y);
		System.out.println(x<=y);
		
	}

}
