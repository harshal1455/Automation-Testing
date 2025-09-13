package com.collectionframework;

import java.util.ArrayList;

public class Arraylist_types {

	public static void main(String[]args) {
		
		ArrayList<Integer> a1=new ArrayList<Integer>();
		
		a1.add(32);
		a1.add(34);
		a1.add(23);
		
		System.out.println("Total elements:"+a1.size());
		
		System.out.println("@@@@@@@@@@@@@@@@@@");
		
		ArrayList<String> loc=new ArrayList<String>();
		
		loc.add("pune");
		loc.add("mumbai");
		loc.add("nashik");
		loc.add("sambhajinagar");
		
		System.out.println("total locations:"+loc.size());
		System.out.println(loc);
		System.out.println("***************");
		
		
		ArrayList<Double> marks=new ArrayList<Double>();
		
		marks.add(89.22);
		marks.add(78.33);
		
		System.out.println("Total marks are:"+marks.size());
		System.out.println(marks);
		
		System.out.println("******************");
		
		ArrayList<Object> emp=new ArrayList<Object>();
		emp.add("sarang");
		emp.add('m');
		emp.add(34);
		emp.add(79.80);
		
		System.out.println(emp);
		
		 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
}
