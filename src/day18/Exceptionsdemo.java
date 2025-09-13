package day18;

import java.util.Scanner;

public class Exceptionsdemo {

	public static void main(String[] args) {
		
		System.out.println("program is started....");
		
		Scanner sc=new Scanner(System.in);
		
		//Example-1
		/*System.out.println("Enter a number.....");
		 
		int num=sc.nextInt();
		
		System.out.println(100/num);// arithematic expressions*/
		
		
		//example-2
		/*int a[]=new int[5];
		
		System.out.println("Enter a position(0-4)");
		int pos=sc.nextInt();
		
		System.out.println("enter a value:");
		int value=sc.nextInt();
		
		a[pos]=value;
		
		System.out.println(a[pos]);
		
		*/
		
		//Example 3
		/*String s="12345";
		int num=Integer.parseInt(s);//number formatexception
		System.out.println(num);*/
		
		
		//example-4
		String s=null;
		System.out.println(s.length());// null point expections
		
		
		
		System.out.println("program is completed ");
		System.out.println("proram is exceucted");
		

	}

}
