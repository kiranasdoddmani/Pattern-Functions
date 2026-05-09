package com.pack;

public class Java_Patterns {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// 1. Print Star Pattern
		/*
		  
		 *
		 **
		 ***
		 ****
		 
		  */
		int n=4;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print('*');
			}
			System.out.println();
		}
		
		// 2. Inverted Star Pattern
		/*
		 
		  ****
		  ***
		  **
		  *
		  
		 */
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n-i-1;j++) {
				System.out.print('*');
			}
			System.out.println();
		}
		
		// 3. Character Print
		/*
		 
		 A
		 B C
		 D E F
		 G H I J
		 
		 */
		
		char ch='A';
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(ch+" ");
				ch++;
			}
			System.out.println();
		}
		
		// 4. Half Pyramid Pattern
		/*
		 
		 1
		 1 2 
		 1 2 3
		 1 2 3 4
		 */
		 
		for(int i=1;i<=n;i++) {
		  for(int j=1;j<=i;j++) {
			  System.out.print(j+" ");
		  }
		  System.out.println();
		}
	}

}


          // Advance Pattern's 

		  package com.pack;

public class Advance_Pattern {
	
	/*  
	 Remember:- 
	     To make Space inside the fig We Have to use this Condition 
	     
	     if(i==1||i==n||j==1||j==n) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
	 
	  */

	// Hollow Reactangle
	/*
	      1 2 3 4 5 -->total cols
	      * * * * * 1
	      *       * 2
	      *       * 3 
	      * * * * * 4  --> total row    
	                 
	 */
	public static void HollowRectangle(int TotalRow,int TotalCol) {
		for(int i=1;i<=TotalRow;i++) {
			for(int j=1;j<=TotalCol;j++) {
				if(i==1||i==TotalRow||j==1||j==TotalCol) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
	
	//  Inverted and Rotated Half Pyramid
	 /*
	   
	  * Here in this we use three loops one is outerloop and two inner loops ,one innerloop for print the spaces and anthor loop for print star
	   1 2 3 4
	         *  1
	       * *  2
	     * * *  3
	   * * * *  4
	   
	  */
	public static void RotatedHalfPyramid(int n) {
		for(int i=1;i<=n;i++) {
			// space
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
				// star
				for(int j=1;j<=i;j++) {
					System.out.print("*");
				}	
				System.out.println();
		}	
	}
	
	// Inverted and Rotated Half Pyramid with Numbers
	/*
	 
	 1 2 3 4 5
	 1 2 3 4
	 1 2 3
	 1 2 
	 1
	 
	 */
	public static void RotatedHalfPyramidWithNum(int n) {
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n-i;j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}
	
	
	// Floyd's Triangle
		/*
		 
		 1
		 2  3
		 4  5  6
		 7  8  9  10
		 11 12 13 14 15 
		 
		 */
	public static void FloydTriangle(int n) {
		int ch=1;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print(ch+" ");
				ch++;
			}
			System.out.println();
		}
	}
	
	
	// 0 - 1 Triangle
			/*
			 
			 * Hint:  (2,1)(3,2)(4,3)(5,4)(5,2)(4,1)(2,0) --> whose value is assigned as Zero
			     But How To Assign So ( Adding Both Matrix it become Odd Number if Sum Become OddNum Then Assign 0 Value else Assign 1 Value)
			     
			 (i,j) --> Vertex
			 (2,1)
			 ((i+j)%2 !=0) --> (i+j)  Vertex
			 
			 
			 1 2 3 4 5
			 
		1	 1
		2	 0 1
		3	 1 0 1
		4 	 0 1 0 1
		5	 1 0 1 0 1 
			 
			 */
	public static void Triangle0and1(int n){
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=i;j++) {
				if((i+j)%2 !=0) {
					System.out.print("0"+" ");
				}else {
					System.out.print("1"+" ");
				}
			}
			System.out.println();
		}
	}
	
	
	
	// ButterFly Pattern
	/*            n=4
	 Hint:-  for 1st row it has 6 spaces so for spaces ((n-i)*2 ) --> Written in Inner Loop of space
	                    (4-1)*2 =6 spaces 
	                    
	         	for(int i=n;i>=1;i--) {    //  For Lower Part Printing We Just Reverse The Loop That's It and Inside loop Similar code Written           
	     
	     1 2 3 4 5 6 7 8
	     *             *
	     * *         * *
	     * * *     * * *
	     * * * * * * * *
	     * * * * * * * *
	     * * *     * * *
	     * *         * *
	     *             *
	 
	  */
	
	public static void ButterFly(int n) {
		for(int i=1;i<=n;i++) {
			 //  Star
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			// Space
			for(int j=1;j<=2*(n-i);j++) {
				System.out.print(" ");
			}
			// Star
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		for(int i=n;i>=1;i--) {    //  For Lower Part Printing We Just Reverse The Loop That's It
			 //  Star
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			// Space
			for(int j=1;j<=2*(n-i);j++) {
				System.out.print(" ");
			}
			// Star
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	
	// Solid Rhombus 
	
	/*
	 
			  * * * *
		     * * * *
		  * * * *
		* * * *
	 
	 */
	
	public static void SolidRhombus(int n) {
		for(int i=1;i<=n;i++) {
			// Space
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			// Star
			for(int j=1;j<=n;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	// Hollow Rhombus Reactangle
	
	/*
					  
				    *****
				   *   *
				  *   *
				 *   *
				*****

	  */
	public static void HollowRhombusReact(int n) {
		for(int i=1;i<=n;i++) {
			// Space
			for(int j=1;j<=(n-i);j++) {
				System.out.print(" ");
			}
			// Star
			for(int j=1;j<=n;j++) {
				if(i==1||i==n||j==1||j==n) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
	}
	
	// Diamond Shape
	
	/*
	   Hint:- Odd Number of Stars so We Use Odd Number calculate formula ie : (2*i-1)
	   
					   *
					  ***
					 *****
					*******
					 *****
					  ***
					   *
	 
	  */
	public static void DaimondShape(int n) {
		for(int i=1;i<=n;i++) {
			// Space
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			// Star
			for(int j=1;j<=2*i-1;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		for(int i=n;i>=1;i--) {
			// Space
			for(int j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			// Star
			for(int j=1;j<=2*i-1;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//	DaimondShape(4);
	//	HollowRhombusReact(5);
	//	SolidRhombus(4);
		
	//	ButterFly(4);
		
	//	Triangle0and1(5);
	//	FloydTriangle(5);
	//	RotatedHalfPyramidWithNum(6);
	//	HollowRectangle(5,4);
	//	RotatedHalfPyramid(4);
	}

}
