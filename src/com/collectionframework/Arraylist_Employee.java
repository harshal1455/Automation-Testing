package com.collectionframework;

import java.util.ArrayList;

public class Arraylist_Employee {

	public static void main(String[] args) {
		
		Employee e1=new Employee(101,"sarang");
		Employee e2=new Employee(101,"harshal");
		Employee e3=new Employee(101,"yash");
		Employee e4=new Employee(101,"sanskruti");
		Employee e5=new Employee(101,"geeta");
		
   ArrayList<Employee> emp=new ArrayList<Employee>();
   
   emp.add(e1);
   emp.add(e2);
   emp.add(e3);
   emp.add(e4);
   emp.add(e5);
   
   for(Employee i:emp)
   {
	   System.out.println(i.eid+"  :"+i.name);   
   }
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
   
	}

}
