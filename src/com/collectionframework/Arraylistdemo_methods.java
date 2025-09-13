package com.collectionframework;

import java.util.ArrayList;

public class Arraylistdemo_methods {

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
	 */
	
	
	public static void main(String[] args) {
		
		ArrayList<Integer> a1=new ArrayList<Integer>();
		
		System.out.println("is list empty before adding ?:"+a1.isEmpty());//true 
		
		a1.add(10);
		a1.add(279);
		a1.add(32);
		a1.add(98);
		a1.add(56);
		System.out.println("After adding elements is list empty?:"+a1.isEmpty());//false
		
		System.out.println("total elements are:"+a1.size());
		
		System.out.println("is 50 is available:?"+a1.contains(50));
		System.out.println("is 279 availble:?"+a1.contains(279));
		
		System.err.println(a1);
		// to remove elements 
		a1.remove(3);
		System.out.println(a1);
		
		
		// add elements at specific position
		
		a1.add(3,77);
		System.out.println(a1);
		
		//to clear th list
		a1.clear();
		
		System.out.println(a1);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
