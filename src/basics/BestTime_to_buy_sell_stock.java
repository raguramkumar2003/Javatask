package basics;

//Input: prices[] = {7, 10, 1, 3, 6, 9, 2}
//Output: 8
//Explanation: Buy for price 1 and sell for price 9. 
//
//Input: prices[] = {7, 6, 4, 3, 1} 
//Output: 0
//Explanation: Since the array is sorted in decreasing order, 0 profit can be made without making any transaction.
//
//Input: prices[] = {1, 3, 6, 9, 11} 
//Output: 10
//Explanation: Since the array is sorted in increasing order, we can make maximum profit by buying at price[0] and selling at price[n-1]

public class BestTime_to_buy_selln cho_stock {
	public static void main(String[] args) {
	
	int arr[] = {7, 10, 1, 3, 6, 9, 2};
	int val=0;
	for(int i=0;i<arr.length;i++ ) {
		for(int j=i+1;j<arr.length;j++) {
			int sum=arr[j]-arr[i];
			 val=Math.max(val, sum);
		}
	}
	System.out.println(val);
}
}