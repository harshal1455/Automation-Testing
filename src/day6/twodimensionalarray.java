package day6;

public class twodimensionalarray {

	public static void main (String[]args) {
		
		// declaring array
		
	/*	int a[][]=new int[3][2];
		
	 a[0][0]=100;
	 a[0][1]=200;
	 
	a[1][0]=300;
	a[1][1]=400;
	
	a[2][0]=500;
	a[2][1]=600;
	
	*/	
		
		//Approach-2
		
		int a[][]= {  {100,200},
				{300,400},
				{500,600}  
				};
	
		
		//Approach-3 
		// find size of an array 
		
		System.out.println("length of rows:"+a.length);
		System.out.println("length of columns:"+a[0].length);
		
		//approach-4
		//read single value from an array 
		
	
	/*	System.out.println(a[1][2]);
		
		// Normal for
		for (int r=0;r<=2;r++)//0123
		{
			for(int c=0;c<=1;c++)//012
			{	   
				System.out.println(a[r][c]+"  ");//100,200,300,400,500
			}
			System.out.println();  */
		
		
		
		//enhanced for loop
		
		for(int arr[]:a)
		{
			
		for (int x:arr)	
		{
		
			System.out.println(x);
			
		}
		
		
		
		}
		
		
		
		
		
			
		
		
		
		
		
		
		
		
		
		
		
		
				
		
		
		
		
		
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	

	
	
	
	
	
	
	
	
	
