package com.collectionframework;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayList_iteration {



		/*
		 * arraylist is class implements lists interface 
		 * underline data structure is dynamic array 
		 * arrayist internal default capacity is 10 virtual segments 
		 * 
		 * arraylist is ordered collection
		 * arraylist allowed duplication
		 * frequent operation is data retrieval
		 * arraylist is not synchronized (at a time we can handle many process)
		 * add(),get(),size(),is empty(),contains(),remove (),clear()
		 * 
		 * Iteration
		 * simple for loop
		 * for each loop
		 * Iterator() 
		 */
		
		public static void main(String[] args) {
			
		
		ArrayList<Integer> a1=new ArrayList<Integer>();
				 
			a1.add(10);
		a1.add(23);
		a1.add(23);
		a1.add(34);
		a1.add(56);
		a1.add(76);
		
		System.out.println("***********Iteration using for loop");
			
		for (int i=0;i<a1.size();i++) {
			
			System.out.println(a1.get(i));
			
		//easy method for
	
			for (Integer i:a1)
			{
				System.out.println(i);
			}
			System.out.println("*********iteration using for each loop******");
			
			
		/*
		 * iterator() is method from iterable interface (parent for collection)
		 * returntype of this method is iterator interface object
		 * 
		 * method 
		 * ======
		 * 
		 * 1.hasnext()
		 * 2.next()e	
		 * 
		 * next will get the element and increment the counter e
		 
		 * Iterator is interface in java
		 * 	
		 */
		Iterator<Integer>  ir=a1.iterator();	
			while(ir.hasNext())
			{
				System.out.println(ir.next()) ;
			}
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		}
			
}
}