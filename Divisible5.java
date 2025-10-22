package com.codegnan.fundamentals;

import java.util.Scanner;

public class Divisible5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int num=sc.nextInt();
		String result=(num%5==0)?"Divisble by 5"
				:"Not Divisbile by 5";
		System.out.println(result);
		sc.close();
	}
}
