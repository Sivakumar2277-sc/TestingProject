package com;

import java.util.Scanner;

public class CountNumFromMtoN {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter m: ");
		
		int m=sc.nextInt();
		
		System.out.println("Enter n: ");
		
		int n=sc.nextInt();
		
		for(int i=m;i<=n;i++) {
			System.out.println(i);
			
		}
		

	}

}
