package com.Arrays;

public class Asc_LeftOrder {

	public static void main(String[] args) {

		int[] arr = {3,4,2,1,7,9,8};
		int mid = arr.length/ 2;
		for (int i = 0; i < mid; i++) {
		   for(int j=0;j<mid-1;j++)
			   if(arr[j]>arr[j+1])
			   {
				   int temp=arr[j];
				   arr[j]=arr[j+1];
				   arr[j+1]=temp;
			   }
		}
		for (int i = mid+1; i <arr.length; i++) {
			  for(int j=mid+1;j<arr.length-1;j++) {
				  if(arr[j]>arr[j+1])
				   {
					   int temp=arr[j];
					   arr[j]=arr[j+1];
					   arr[j+1]=temp;
				   }
			  }
			}
		
		System.out.println("Enter array elements:");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" "); 
		}
       
	}
}
