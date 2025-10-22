package com.codegnan.fundamentals;

import java.util.Scanner;

public class PosNegZero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int num=sc.nextInt();
		String result=(num>0)?"Positive"
				:(num<0)?"Negative"
						:"zero";
		System.out.println(result);
		sc.close();
	}
}
