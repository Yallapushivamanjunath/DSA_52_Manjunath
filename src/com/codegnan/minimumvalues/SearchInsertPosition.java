package com.codegnan.minimumvalues;

public class SearchInsertPosition {
	

	    public static int searchInsert(int[] arr, int target) {
	        int low = 0;
	        int high = arr.length - 1;

	        while (low <= high) {
	            int mid = (low + high) / 2;

	            if (arr[mid] == target) {
	                return mid; // target found
	            } 
	            else if (arr[mid] < target) {
	                low = mid + 1; // search right side
	            } 
	            else {
	                high = mid - 1; // search left side
	            }
	        }

	        return low; // insertion position
	    }

	    public static void main(String[] args) {
	        int[] arr = {1, 3, 5, 6};

	        System.out.println(searchInsert(arr, 5)); // Output: 2
	        System.out.println(searchInsert(arr, 2)); // Output: 1
	        System.out.println(searchInsert(arr, 7)); // Output: 4
	    }
	}
