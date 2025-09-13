package day15;

     class bank 
     {
    	 double roi()
    	 {
    		return 0; 
    	 }	 
     }

class hdfc extends bank 
{
	double roi ()
	{
       return 10.5;
	}
}


class sbi extends bank 
{
	double roi()
	{
	return 12.5;
	}
}


public class overridingdemo {

	public static void main(String[] args) {
		

		hdfc hf=new hdfc();
		System.out.println(hf.roi());
		
		
		sbi sb=new sbi();
		System.out.println(sb.roi());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
