package basics;

public class ConditionalStatement {
	public static void main(String [] args) {
//		int a=5,i=1;
//		
//		
//	if(a<=5) {
//		
//		i--;
//		i++;
//		
//		if(i<=a) {
//			System.out.println(i*10);
//			i++;
//			i--;
//			System.out.println(i*10);
//		}
//		
//		
//	}
//	if(a>18) {
//		System.out.println("eligible to vote");
//	}
//	else {
//		System.out.println("not eligible");
//		
//	}
		
	int a=10,b=20,c=30;
	 if(a>b && a>c) {
		 System.out.println("a is greater");
	 }
	 else if(b>a && b>c) {
		 System.out.println("b is greater");
	 }
	 else {
		 System.out.println("c is greater");
	 }
	}

}
