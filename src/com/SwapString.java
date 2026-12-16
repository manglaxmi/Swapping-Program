package com;

public class SwapString {

	public static void main(String[] args) {

		String s1 = "Java";
		String s2 = "Python";
		String swap;
		// String temp;
		swap = s1;
		s1 = s2;
		s2 = swap;

		System.out.println("s1: " + s1);
		System.out.println("s2: " + s2);
	}

}
