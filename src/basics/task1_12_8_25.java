package basics;
import java.util.Scanner;


//Input: arr[] = [0, -1, 2, -3, 1], target = -2
//Output: true
//Explanation: There is a pair (1, -3) with the sum equal to given target, 1 + (-3) = -2.
//
//Input: arr[] = [1, -2, 1, 0, 5], target = 0
//Output: false
//Explanation: There is no pair with sum equals to given target.
public class task1_12_8_25 {
	public static void main(String [] args) {
//		Scanner sc=new Scanner(System.in);
	   int [] arr= {0, -1, 2, -3, 1};
	   int target=-2;
	   boolean found=false;
	 
	   for(int i=0;i<arr.length;i++) {
		   for(int j=i+1;j<arr.length;j++) {
		   if(arr[j]+arr[i]==target) {
			   found= true;
			   break;
		   }
		  
		   }
	   }
	   System.out.println(found);
	   
		
		
	}

}
