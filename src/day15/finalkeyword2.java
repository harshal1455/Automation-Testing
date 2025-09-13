package day15;

    class test1
    {
    	
    	 final void m()
    	{
    		
    		System.out.println("this is the method from test1");
    	}
    }


class test2  extends test1 
{
	void m()// Incorrect,bcoz m() is the final keyword 
	{
		System.out.println("this is the m method from test2... ");
	}
}






public class finalkeyword2 {
public static void main(String[]args) {
}
}