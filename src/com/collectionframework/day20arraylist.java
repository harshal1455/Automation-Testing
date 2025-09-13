package com.collectionframework;

import java.util.ArrayList;

public class day20arraylist {


		
		/*
		 * arraylist is class implements lists interface 
		 * underline data structure is dynamic array 
		 * arrayist internal default capacity is 10 virtual segments 
		 * 
		 * arraylist is ordered collection
		 * arraylist allowed duplication
		 * arraylist is not synchronized (at a time we can handle many process)
		 */
		
		
		
		
	public static void main (String[]args) {
		  // ways to declare arraylist
		  // generic
		
		
		    ArrayList<Integer> a1 = new ArrayList<Integer>();
		    a1.add(20);
		    a1.add(45);
		    a1.add(79);
		
		System.out.println(a1);

		int num = a1.get(0);
		System.out.println(num);
		
		
		
		/*
		//ways to declare arraylist
		//1.non-generic is not type safe 2.it need type casting 
		
		
		ArrayList al=new ArrayList();
		
		al.add(101);
		al.add("sarang");
		al.add("harshal");
		
		
		System.out.println(al);
		
		int num=(int)al.get(0);
		System.out.println(num);
		
		*/
		
		
		
		
		
		
	}
	
}
