package day13;

public class Staticdemo {

   static int a=10;	// static variable 
    int b=20;// non static variable 
    
    static void m1 ()  // static method 
    {
    	System.out.println("this is m1 static method ");
    }
	
	void m2  ()// non static method 
	
	{
		System.out.println("thos is m2 non static method ");
	}
	
	void m()// non static method 
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
	}

	/*public static void main (String[]args) {
		
		// static method can access static void 
		
		System.out.println(a);
		m1();
		
		
		// System.out.println(b);// cannot access bcoz b is non static varible 
		//m2();		//m2 is non static 
		
		
		//2) static method can access non-static stuff through object.
		Staticdemo sd=new Staticdemo();
		System.out.println(sd.b);
		sd.m2();
	}*/
}
