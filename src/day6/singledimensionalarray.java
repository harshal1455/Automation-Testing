package day6;

public class singledimensionalarray {

	
	public static void main (String[]args) {
		
		
		// declaring an array 
		//Approach
		
		int a[]=new int[5];
		
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
		
		
		// Approach-2
		
	/*	int a[]= {100,200,300,400,500};
		
		// Find the length of array 
		
		System.out.println(a.length);   
		
		// Read single values from an array
		
		System.out.print(a[4]);// here 4 is an index number 
		
		
		// Reading all the values from array 
		// Normal for loop 
		
		for (int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
			
		}*/
		
		// enhanced forloop/for....each loop 
		
		for (int x:a) {
			
			System.out.print(x);
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
}
