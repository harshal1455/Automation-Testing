 package day18;

import java.util.Scanner;

public class Handlexpections {

	 
	
public static void main(String[] args) {
		
		System.out.println("program is started....");
		
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println("Enter a number.....");
		 int num=sc.nextInt();
		
		 try 
		 {
			 System.out.println(100/num);
		 }
		 catch(ArithmeticException e)
		 {
			 System.out.println("invalid data ");
		 }
		System.out.println(100/num);// arithematic expressions
		
		
		System.out.println("program is completed ");
		System.out.println("proram is exceucted");
		
	
	
	
	
}	
}
