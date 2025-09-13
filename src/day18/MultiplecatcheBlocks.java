package day18;

public class MultiplecatcheBlocks {

	public static void main(String[] args) {
		
		
		System.out.println("program is started...");
		
		String s=null;
		try
		{
		System.out.println(s.length());
		}
	   /*	catch(ArithmeticException e)
		{
			System.out.println("handled exceptions ");
			System.out.println(e.getMessage());
		}
		catch(NullPointerException e)
		{
			
				System.out.println("handled exceptions ");
				System.out.println(e.getMessage());		
			
			
		}
		catch(NumberFormatException e )
		{
			System.out.println("handled exceptions ");
			System.out.println(e.getMessage());		
		}
		System.out.println("program is finished.............");*/
		
		
		catch (Exception e)
		{
				System.out.println("handled exceptions ");
				System.out.println(e.getMessage());		
			
		}
	}
}
