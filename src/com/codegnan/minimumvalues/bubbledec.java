package com.codegnan.minimumvalues;

import java.util.Arrays;

public class bubbledec {
	public static void bubblesort(int arr[]) {
		int count=0;
		for(int i =0;i<arr.length-1;i++) {
			 boolean swapped=false;
			for(int j =0;j<arr.length-i-1;j++) {
				if(arr[j]<arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
					swapped=true;
					count++;
				}
			}
			if(!swapped) {
				break;
			}
			
		}
		System.out.println(count);
	}
	public static void main(String[] args) {
		int arr[]= {5,6,9,4,8,2};
		bubblesort(arr);
		System.out.println(Arrays.toString(arr));
		
	

}

}
