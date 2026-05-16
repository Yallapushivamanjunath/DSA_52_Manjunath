package com.codegnan.minimumvalues;

import java.util.Stack;

public class MinStack{
  //create two strack
	Stack<Integer> stack = new Stack();
	Stack<Integer> minStack= new Stack();;
	
	//pushing operation
	public void pushing(int val) {
		stack.push(val);
		if(minStack.isEmpty() || val<=minStack.peek()) {
			minStack.push(val);
		}
	}
	
		//pop operation
	public void popping() {
		if(stack.peek().equals(minStack.peek())){
			minStack.pop();
	}
		stack.pop();
	}
	//peek operation
		public int topEle() {
			return stack.peek();
			
		}
	 public int getmin() {
		 return minStack.peek();
	 }
	 
	 public static void main(String[] args) {
		 MinStack gm= new MinStack();
		 gm.pushing(5);
		 gm.pushing(-3);
		 gm.pushing(0);
		 gm.pushing(-2);
		 gm.pushing(4);
		 
		System.out.println("top element:"+gm.topEle());
		 System.out.println("get minimum:+"+gm.getmin());
		 
			System.out.println("top element:+"+gm.topEle());
			 System.out.println("get minimum:+"+gm.getmin());
		  
	 }
		
		
	

}
