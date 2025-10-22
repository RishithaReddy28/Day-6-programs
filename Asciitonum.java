package com.codegnan.fundamentals;

import java.util.Scanner;

public class Asciitonum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter charcater");
		char ch=sc.next().charAt(0);
		int asciiValue=(int)ch;
		System.out.println(asciiValue);
		sc.close();
	}

}
