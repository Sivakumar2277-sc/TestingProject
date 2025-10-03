package com;

import java.util.Scanner;

public class SwapWithout3rdVaraiable {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter m: ");
		
		int m=sc.nextInt();
		
		System.out.println("Enter n: ");
		
		int n=sc.nextInt();
		m=m+n;
		n=m-n;
		m=m-n;
		System.out.println("After swap: m="+m +" ,n= "+ n);
	}

}
