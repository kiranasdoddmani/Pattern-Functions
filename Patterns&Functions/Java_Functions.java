package com.pack;

public class Java_Functions {
   /*
    
     Java is called a portable language because Java code can run on different systems without changing the program source
     Java Follows :- Write Once, Run Anywhere (WORA)
     
     // Bulit in function and user defined function
       
      * Built in Function like Math.pow , Math.sqrt , Sc.nextInt() etc.....  These are Bulit in Function
      * User Defined Function like We Write Function ex:- CalSum ,PrintHello  etc.. write a our own functions By Analayzing the probelm is called UserDefined Function
      * Most Of we write Userdefined Functions Code
     
    Function are The Block of Code Which Can Be Written InSide The Class 
    Functions are also called as Methods
       which can return type like int,float,string,void But Void doesn't return
       
       Return Type ClassName(){
       // Body
        * return statement;
       }
       
       public static void main(String[] args) Here:
       Public Static is(Access Modifier),Void is(Return Type), Main is(Main function),(String[] args) is(Input field) of main function
       
       ex:- 
       
       public class Java_Functions{
       
     [ ( 
       public static void printHello(){                  --> This is Function / Method Create
       System.out.println("Hello JavaWorld");
       }
       )]
       
       public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
       }
       
       Fuction call :- Method / function can be Called By Method/Function Call
       Calling method By Creating an Object But if We Use Static We Can Call the Method Without Creating An Object
       
       
    */
	
	
	// WithOut Static 
	 class Java_Functions1{
	public void PrintHello() {
		System.out.println("Welcome Java Portable Programming Language");
	}
	}
	 
	 // With Static 
	 public static void PrintWorld() {
		 System.out.println("I am JavaDeveloper");
	 }
	 
	 
	 //  Parameters And Arguments
	 /*  
	   
	    Arguments are also Called as ActualParameter 
	      
	      What Happens In Memory ?
	          In Memory When function is Called then their Will Some Memory Will be Reserved in the Memory In the form of Stack
	          
	           Function will be arranged in Memory in the form of Stack
	    
	    */
	 
	 public static void CalSum1(int a,int b) {   // --> Parameters
		 int sum=a+b;
		 System.out.println("Sum of Two Numbers is:"+sum);
	 }
	 
	 /*
	   They Are Two Ways to pass the arguments in to Functions/Methods
	        They Are:-
	        1. Call By value
	        2. Call By reference
	        
	        In Most of Java Programming We Use Call By Value
	            Call By Value Means --> We pass An Arguments in to Function
	               In Function these arguments are consider as temprory Original numbers Work with only Function
	               
	            Call By Reference --> Here We Pass an Reference Numbers It can be See In Array's   
	   */
	 
	 //  Call By Value:-
	         public static void SawpNum(int a,int b) {
	        	 int temp=a;
	        	 a=b;
	        	 b=temp;
	        	 
	        	 System.out.println("The Value of a is:"+a);
	        	 System.out.println("The Value of b is:"+b);
	         }
	         
	         
	  //  Call By Reference:-
	         public static void SawpNum2(int a,int b) {
	        	 int temp=a;
	        	 a=b;
	        	 b=temp;
	        	
	         }
	         
	  // Call By value in case of Array It pass Arguments as Reference
	       public static void ChangeVal(int arr[]) {
	    	   arr[0]=100;
	       }  
	       
	   
	  //  Method Overloading
	       /*
	       
	        Method Overloading Means Which Contain Contain Same Name But Different DataType and Different Parameter
	               Method Is depend on Different Parameter And Datatype
	               
	               if it is same datatype and same parameter it show an error
	        
	         */
	       
	       public static void CalSum(int a ,int b,int c) {
	    	   int sum=a+b+c;
	    	   System.out.println(sum);
	       }
	       
	       public static void CalSum(float a ,float b,float c) {     // Same Name But Different DataType
	    	   float sum=a+b+c;
	    	   System.out.println(sum);
	       }
	       public static void CalSum(int a ,int b) {                 // Same name But Different Parameter 
	    	   int sum=a+b;
	    	   System.out.println(sum);
	       }

	       
	       
	       // Scope
	       /*
	        
	        1. Function Scope
	        2. Block Scope
	        
	        Function Scope Means We Write a Code Inside the Function is Called Function Scope
	        
	        Ex:- public static void CalSum(int a ,int b,int c) {
	    	   int sum=a+b+c;
	    	   System.out.println(sum);   --> Function Scope Here CalSum is a Function Written code inside the Calsum function is called Fucntion Scope
	       }
	        Block Scope Means We Write a Code Inside The {} (Flower Brackets) it is Called Block Scope
	        
	             Inside the Class We Write {
	               We Write lot of functions is called as Block Scope
	             }
	             
	        */
	       
	    
	   // Variable Arguments In Java  
	       
	       /* 
	              (...) (3 dots) Varags
	         Insted of decalring the one,two,three etc.. parameter's one by one We use vargs By Using Varags We Can DeClare infinite Parmaters 
	         
	          public static void Vargs(int ...num){
	                     //  ...Variable_name is called Varags
	          }
	          
	          ex:-
	          
	          */
	       
	       // WithOut vargs
	       
	       public static void WithOutVarags(int a ,int b,int c) {
	    	   int sum=a+b+c;
	    	   System.out.println("The Sum of Vlaue's WithOut Varags:-"+sum);
	       }
	       
           // With vargs
	       
	       public static void WithVarags(int ...num) {
	    	   int sum=0;
	    	  for(int e:num) {
	    		  sum+=e;
	    	  }
	    	  System.out.println("The Sum of Vlaue's With Varags:-"+sum);
	       }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	//	Java_Functions outer=new Java_Functions();   //  --> Create Outer Object
	//	Java_Functions1 obj=outer.new Java_Functions1();   // --> Create Inner Object
	//	obj.PrintHello();
		
	//	PrintWorld();
		
	//	CalSum1(4,6);   //  --> Arguments
		
	//	SawpNum(6,4);
		
//		int a=6;
//		int b=4;
//		SawpNum2(a,b);
//   	 System.out.println("The Value of a is:"+a);
//   	 System.out.println("The Value of b is:"+b);
//   	 
   	 int arr[]= {10,20,30,40,50};
   	 ChangeVal(arr);
   	 System.out.println("The FirstIndex Value o Array is:-"+arr[0]);  
   	 /*
   	  
   	  Here See in Array Value Changed Bcz of it Pass An Referece Hence it is Way of Call By Reference
   	   
   	  */
   	 
   	 
   	 //  Varags...
   	    WithOutVarags(1,2,3);
     	WithVarags(1,2,3);
	}

}



   // Functions Basic Solved Questions 

   package com.pack;

public class JavaFunctions_Probelms {
	
	/*
	 Note:-
	      Remember If u want lastdigit of Number Then We Use (%) Module Operator
	                If u want Reduce the Number Then We Use (/) Divisibel Operator
	                
	                Remember :- When We Write Code on BinToDec  %10,/10,Math.pow(2,pow)
	                                When We Write Code on DecToBin  %2,/2,Math.pow(10,pow)
	                                
	  */
 
	// Product of Two Sum
//	     public static void Sum(int a,int b) {
//		   int sum=a+b;
//		     System.out.println(sum);
//	   }
	
	public static int Sum(int a,int b) {
		return a+b;
	}
	
	// Factorial of n
	public static int factorial(int n) {
		int fact=1;
		for(int i=1;i<=n;i++) {
			fact=fact*i;
		}
		return fact;
	}
	
	// Binomial Coefficient
	/*  
	  
	   n!/r!(n-r)!   --> Binomial Coefficient Equation
	   
	  */
	
	public static int BioCoff(int r,int n) {
		int r_fact=factorial(r);
		int n_fact=factorial(n);
		int nrfact=factorial(n-r);
		
		int BioCoff=n_fact/r_fact*nrfact;
		return BioCoff;
		
	}
	
	// Check if Number is Prime or Not
	/*
	 
	 Note:-
	     loop will start from Two Becoz if it is start from 1 then all number Become ==0 bcz (n%1==0) here condn become true so We start Loop from Two
	 
	  */
	public static void IsPrime(int n) {
		boolean isprime=true;
		for(int i=2;i<=n-1;i++) {    
			if(n%i==0) {
				isprime=false;
			}
		}
			if(isprime==true) {
				System.out.println("The Given Number is Prime");
			}
			else {
				System.out.println("The Given Number is not Prime");
			}
		}
	
	// Optimized Code 
	/*
	 
	       false means The Given Number is prime Number
	       true means The Given Number is not Prime Number
	       
	  */
	public static boolean CheckPrime(int n) {
		
		for(int i=2;i<=n-1;i++) {
			if(n%i==0) {
				return false;  
			}
		}
		return true;
	}
	
	// Print PrimeNumbers In Range
	public static void PrintPrimeNum(int n) {
		for(int i=2;i<=n;i++) {
			if(CheckPrime(i)) {
			System.out.println("The Prime Numbers are :"+i);
		}
	}
	}
	
	// Binary to Decimal 
	public static void BinToDec(int n) {
		int binary=0;
		int pow=0;
		while(n>0) {
			int lastdigit=n%10;
			binary=(int) (binary+(lastdigit*(Math.pow(2,pow))));
			pow++;
			n=n/10;
		}
		System.out.println(binary);
	}
	
	
	// DecToBin
	public static void DecToBin(int n) {
		int decimal=0;
		int pow=0;
		while(n>0) {
			int lastdigit=n%2;
			decimal=(int) (decimal+(lastdigit*(Math.pow(10, pow))));
			pow++;
			n=n/2;
		}
		System.out.println(decimal);
	}
	
	// Write a Java method to compute the averageof three numbers
	public static void AvregeNum(int a,int b,int c) {
		int sum=a+b+c;
		int AvgSum=sum/3;
		System.out.println(AvgSum);
	}
	
	// Check If The Number is Even Then Return True and if not Even Written False
	
	public static void IsEven(int num) {
		if(CheckNum(num)) 
		{
			System.out.println("The Given Number is Even Number");
		}
		else 
		{
			System.out.println("The Given Number is Not Even Number");
		}
	}
	
	public static boolean CheckNum(int n) {
		if(n%2==0)
		{
			return true;
		}else
		{
			return false;
		}
	}
	
	// Palindrome Probelm
	/*
	 Palindrome means Check The Number from the first and last if it is equall Then it is Palindrome 
	     example:- 121==121 ,madam==madam
	     
	     int original=num; this line must we written bcz At the end of loop number become reduce to zero
	         finally it compare 0==121 so
	              if the number is palindrome it show error so We use this line bcz it store the original number compare with revNumber
	                        i.e 121==121
	                           (original)==(rev)
	  */
	
	public static void Palindrome(int num) {
		int original=num;
		int rev=0;
		while(num>0) {
			int lastdigit=num%10; 
			rev=rev*10+lastdigit;     // for Storing the number
			 num=num/10;
		}
		if(original==rev) {
			System.out.println("The Given Number is Palindrome");
		}
		else {
			System.out.println("The Given Number is not Palindrome");
		}
	}
	
	// Write a Java method to compute the sum of the digits in an integer
	
	     public static void SumofDigits(int num) {
	    	 int sum=0;
	    	 while(num>0) {
	    		 int lastdigit=num%10;
	    		 sum=sum+lastdigit;
	    		 num=num/10;
	    	 }
	    	 System.out.println(sum);
	     }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=121;
		
		SumofDigits(n);
	//	Palindrome(n);
		
	//	IsEven(3);
		
	//     AvregeNum(1,2,3);	

	//	Sum(6,4);
	//	System.out.println(Sum(6,4));
		
	//	factorial(3);
		
	//	System.out.println(BioCoff(2,3));
		
	//	IsPrime(9);
		
	//	System.out.println(CheckPrime(9));
		
	//	PrintPrimeNum(20);
		
	//	BinToDec(101);
	//	DecToBin(5);
	}

}
