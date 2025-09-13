package day13;

public class staticmain {

	public static void main(String[] args) {
		
             // static method can access static void 
		
	System.out.println(Staticdemo.a);
	Staticdemo.m1();
				
				
    // System.out.println(b);// cannot access bcoz b is non static varible 
	//m2();		//m2 is non static 
				
	
    //2) static method can access non-static stuff through object.
	Staticdemo sd=new Staticdemo();
	//System.out.println(sd.b);
	//sd.m2();
		
		sd.m();
		
		
		
		
		
		
		
		
		
	}

}
