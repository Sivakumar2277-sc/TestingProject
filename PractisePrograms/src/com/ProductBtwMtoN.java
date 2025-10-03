package com;

import java.util.Scanner;

public class ProductBtwMtoN {

	public static void main(String[] args) {
		
		
	Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter m: ");
		
		int m=sc.nextInt();
		
		
		System.out.println("Enter n: ");
		
		int n=sc.nextInt();
		
		int product=0;
		for(int i=m;i<=n;i++) {
			product*=1;
		}
		System.out.println("product= "+product);
	}

	}

