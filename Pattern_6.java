package com.codegnan.Patternexamples;

public class Pattern_6 {

	public static void main(String[] args) {
		
		
		/*
		  
		 
		for(int i=5;i>0;i--) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		* * * * * 
		* * * * 
		* * * 
		* * 
		* 
		
		*/
		
		
		/*
		  
		 
		for(int i=0;i<5;i++) {
			for(int j=1;j<=5-i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		
		* * * * * 
		* * * * 
		* * * 
		* * 
		* 
		 
		 
		*/
		
		
		
		/*
		
		for(int i=0;i<5;i++) {
			for(int j=1;j<=5-i;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
		
		1 2 3 4 5 
		1 2 3 4 
		1 2 3 
		1 2 
		1 
		
		
		
		*/
		
		
		
		/*
		  
		  
		 
		for(int i=0;i<5;i++) {
			for(int j=1;j<=5-i;j++) {
				System.out.print((6-j)+" ");
			}
			System.out.println();
		}
		
		
		5 4 3 2 1 
		5 4 3 2 
		5 4 3 
		5 4 
		5 
		
		
		*/
		
		
		
		/*
		
		for(int i=0;i<5;i++) {
			for(int j=1;j<=5-i;j++) {
				System.out.print((i+1)+" ");
			}
			System.out.println();
		}
		
		1 1 1 1 1 
		2 2 2 2 
		3 3 3 
		4 4 
		5
		
		 
		 */
		
		
		/*
		 
		  
		 
		for(int i=0;i<=5;i++) {
			for(int j=1;j<=5-i;j++) {
				System.out.print((5-i)+" ");
			}
			System.out.println();
		}
		
		5 5 5 5 5 
		4 4 4 4 
		3 3 3 
		2 2 
		1 
		
		
		*/
		
		
		/*
		
		for(int i=0;i<=5;i++) {
			for(int j=1;j<=5-i;j++) {
				System.out.print((char)(96+j)+" ");
			}
			System.out.println();
		}
		
		a b c d e 
		a b c d 
		a b c 
		a b 
		a 
		
		
		*/
		
		
		
		/*
		 
		
		for(int i=0;i<=5;i++) {
			for(int j=1;j<=5-i;j++) {
				System.out.print((char)(102-j)+" ");
			}
			System.out.println();
		}
		
		
		e d c b a 
		e d c b 
		e d c 
		e d 
		e 

		
		*/
		
		
		/*
		
		for(int i=0;i<=5;i++) {
			for(int j=1;j<=5-i;j++) {
				System.out.print((char)(96+i)+" ");
			}
			System.out.println();
		}
		
		a a a a 
		b b b 
		c c 
		d 
	
	*/
		
		
		
		
		
		for(int i=0;i<=5;i++) {
			for(int j=1;j<=5-i;j++) {
				System.out.print((char)(101-i)+" ");
			}
			System.out.println();
		}
		
		//e e e e e 
		//d d d d 
		//c c c 
		//b b 
		//a 
		
		
		
	}

}
