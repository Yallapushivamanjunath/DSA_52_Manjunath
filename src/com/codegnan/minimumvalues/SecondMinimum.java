package com.codegnan.minimumvalues;

public class SecondMinimum {
	public static int second(int[] arr) {
		 int first;
		 int second;
		 if(arr[0]<arr[1]) {
			 first=arr[0];
			 second=arr[1];
		 }else {
			 first=arr[1];
			 second=arr[0];
		 }
		 for(int i=2;i<arr.length;i++) {
			 if(arr[i]<first) {
				 second=first;
				 first=arr[i];
			 }else if(arr[i]<second && arr[i]!=first) {
				 second=arr[i];
			 }
		 }
		 if(first==second) {
			 System.out.println("there is no second largest element");
			 return -1;
		 }
		 return second;
	}
	public static void main(String[] args) {
		int arr[]= {23,39,45,47,50};
		int result=second(arr);
		if(result!=-1) {
			System.out.println(result);
		}
	}
}
