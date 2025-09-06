package com.codegnan.Patternexamples;

import java.util.Scanner;

public class Pattern_4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//outer for loop talks about row,here i as a row
		for(int i=1;i<=5;i++) {
			//inner for loop talks about columns ,here j as a column
			for(int j=1;j<=5;j++) {
				
				//System.out.print((char)(96+j)+" ");
				//System.out.print((char)(102-j)+" ");
				//System.out.print((char)(96+i)+" ");
				System.out.print((char)(102-i)+" ");

				
			}
			System.out.println();
		}
		sc.close();
	}

}
