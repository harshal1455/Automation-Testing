package day9;

public class reversestring {

	public static void main (String[]args) {
		
		/*String s="welcome";
		String rev="";
		
		for (int i=s.length()-1;i>=0;i--)
		{
			rev=rev+s.charAt(i);
			
		}
		 System.out.println("reverse string is:"+rev);*/
		
		 
		 //Approach-2
		 // without using a string methods
		 
		 String s="welcome";
		String rev="";
		
		char a[]=s.toCharArray();
		 
		for (int i=a.length-1;i>=0;i++)
		
		{
			rev=rev +a[i];
		}
		System.out.print("reverse string is:"+rev);
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
}
