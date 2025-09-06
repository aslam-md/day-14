package com.codegnan.Patternexamples;

public class Pattern_7 {

	public static void main(String[] args) {
		
		
		/*
		
		int n = 5; // number of rows

        for (int i = 0; i < n; i++) {
            // print spaces
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            // print stars
            for (int j = i; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
	
		
		*****
		 ****
		  ***
		   **
		   	*
		
		*/
		
		
		/*
		
		for(int i=1;i<=5;i++) {
			
			for(int j=1;j<i;j++) {
				
				System.out.print(" ");
			}
				for(int j=i;j<=5;j++) {
					
					System.out.print(j);
				}
				System.out.println();
			}
			
		
		12345
		 2345
		  345
		   45
		    5

		
		*/
		
		
		/*
		
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
				
			}
			for(int j=i;j<=5;j++) {
				System.out.print(6-j);
			}
			System.out.println(" ");
		}
		
		
		54321 
		 4321 
		  321 
		   21 
		    1 
		
		
		*/
		
		/*
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			for(int j=i;j<=5;j++) {
				System.out.print(i);
			}
			System.out.println();
		}
		
		
		11111
		 2222
		  333
		   44
		    5
		
		    
		 */
		
		
		
		
		/*
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			for(int j=i;j<=5;j++) {
				System.out.print(6-i);
			}
			System.out.println();
		}
		
		
		55555
		 4444
		  333
		   22
		    1
		    
		    
		    */
		
		
		
		/*
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			for(int j=i;j<=5;j++) {
				System.out.print((char)(96+j));
			}
			System.out.println();
		}
		
		
//		abcde
//		 bcde
//		  cde
//		   de
//		    e
		
		*/
		
		
		
		/*
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			for(int j=i;j<=5;j++) {
				System.out.print((char)(102-j));
			}
			System.out.println();
		}
		
		
		edcba
		 dcba
		  cba
		   ba
		    a


		*/
		
		
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<i;j++) {
				System.out.print(" ");
			}
			for(int j=i;j<=5;j++) {
				System.out.print((char)(96+i));
			}
			System.out.println();
		}
		
//		aaaaa
//		 bbbb
//		  ccc
//		   dd
//		    e

		
	}

}
