package com.Arrays;

import java.util.Scanner;

public class HighestProfit {
	
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		int arr[]= {10,1,9,6,13,27,96};
		int maxprofit=0;
		int p=0;
		int s=0;
		for(int i=0;i<arr.length;i++) {		//purchase
			for(int j=0;j<arr.length;j++) {		//sell
				if(i<j) {
					int profit=arr[j]-arr[i];
						if(maxprofit<profit) {
							 p=i;
							 s=j;
							 maxprofit=profit;
						}
				}				
			}
			
		}
		System.out.println("Purcahse Day is: "+p);
		System.out.println("Selling Day is: "+s);
		System.out.println("Your MaxProfit is: "+maxprofit);
		
		sc.close();
	}
}
