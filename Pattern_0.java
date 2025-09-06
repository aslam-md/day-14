package com.codegnan.Patternexamples;

import java.util.Scanner;

public class Pattern_0 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//outer for loop talks about row,here i as a row
		for(int i=1;i<=10;i++) {
			//inner for loop talks about columns ,here j as a column
			for(int j=1;j<10;j++) {
				System.out.print("* ");
				
			}
			System.out.println();
		}
	}

}
