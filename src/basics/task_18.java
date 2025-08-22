package basics;
import java.util.*;

public class task_18 {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter the 1st number :");
		String  a=sc.nextLine();
		System.out.print("enter the 2nd number :");
		String b=sc.nextLine();
		System.out.print("enter the  operator :");
		
		String s=sc.nextLine();
		
		boolean doublenumber=false;
		
		if(a.contains(".")|| b.contains(".")) {
			doublenumber=true;
		}
		
		if(doublenumber) {
			double d1=Double.parseDouble(a);
			double d2=Double.parseDouble(b);
			
			
			switch (s) {
			case "+" : System.out.println(d1+d2);
			break;
			case "-" : System.out.println(d1-d2);
			break;
			case "*" : System.out.println(d1*d2);
			break;
			case "/" : System.out.println(d1/d2);
			break;
			case "%" : System.out.println(d1%d2);
			break;
			default : System.out.println("invalid operator");
			}
			
		}
		
		else {
			int n1=Integer.parseInt(a);
			int n2=Integer.parseInt(b);
			
			switch(s) {
			case "+" : System.out.println(n1+n2);
			break;
			case "-" : System.out.println(n1-n2);
			break;
			case "*" : System.out.println(n1*n2);
			break;
			case "/" : System.out.println(n1/n2);
			break;
			case "%" : System.out.println(n1%n2);
			break;
			default : System.out.println("invalid operator");
			
			
			
			}
			

		}
		String s1,s2;
		System.out.println("enter the string s1 : ");
		 s1=sc.nextLine();
		System.out.println("enter the string s2 : ");
		 s2=sc.nextLine();
		 System.out.println(s1+" "+s2);
		

			
		sc.close();
		

		}

}
