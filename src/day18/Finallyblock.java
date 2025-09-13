package day18;

public class Finallyblock {

	public static void main(String[] args) {
		
		String s=null;
		try
		{
			System.out.println(s.length());
		}
			
	
					
			
				catch(NullPointerException e )
				{
					System.out.println("handled exceptions ");
					System.out.println(e.getMessage());		
				}
				
				finally
				{
					System.out.println("you entered into finally block ");
				}
				
				System.out.println("program is finished.............");
		
	

	}

}