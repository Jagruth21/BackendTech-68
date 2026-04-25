package com.Arrays;

public class CountNum {

	public static void main(String[] args) {
		int arr[] = { 1, 12, 133, 15, 2 };		
		for (int i = 0; i < arr.length; i++) {
			int count=0;
			int b=arr[i];
			while(b!=0) {
				b=b/10;	
				count++;
			}
			b=b*10+count;		
			System.out.print(arr[i]+""+count+" ");
		}
	}
}
