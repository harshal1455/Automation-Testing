package day11;

public class Constructordemo {

    int x,y;	
    Constructordemo() //default constructor 
	{
		x=100;
		y=400;
		
	}
	
    Constructordemo(int a,int b) //parameterized constructor 
	{
		x=a;
		y=b;
	}
	
	void sum()
	{
		System.out.println(x+y);
	}
	
	public static void main (String[]args) {
		
		//Constructordemo cd=new Constructordemo();// invoke default constructor
		Constructordemo cd=new Constructordemo(10,20);// invoke parametired constructor 
	cd.sum();
	
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
