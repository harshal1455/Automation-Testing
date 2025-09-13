package day16;

    interface shape 
  {
    	int length=10;// final & static 
    	int width=20;// final static 
    	
    	void circle(); // abstract method 
    	
    	default void square()
    	{
    		System.out.println("this is the square method-default method ");
    	}
    	
    	static void rectangle()
    	{
    		System.out.println("this is rectangle-static method ");
    	}
    	
    	
    	
  }


public class Interfacedemo implements shape 
{
	
	 public void circle ()
	{
		System.out.println("this is circle-abstarct method.....");
	}
	

	public static void main(String[] args) {
	
		//Interfacedemo ihms=new Interfacedemo();
		//ihms.circle();//abstract
		//ihms.square();//default 
		
		//shape.rectangle();  // static method can directly acccess from interface 
		
		// senario-2
		
		shape sh=new Interfacedemo();		
		
		sh.circle();//abstarct
		sh.square();// default 
		
		
		shape.rectangle();//static method can directly access from interface 
		
	}

}
