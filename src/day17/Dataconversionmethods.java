package day17;

public class Dataconversionmethods {

	public static void main(String[] args) {
		
		// string---->int 
		
		// String s="welcome";// welcome is int //cannot convert into int

		
	/*	String s1="10";
	    String s2="20";
		
	    
	    System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));*/
		
		// string---to double 
		
		/*String s1="10.5";
		String s2="21.5";
		
		System.out.println(Double.parseDouble(s1)+Double.parseDouble(s2));*/
		
		
		//string---to boolean 
		//String s="selenium ";// other than true if you pass anything that will be return as false 
		//System.out.println(Boolean.parseBoolean(s));
		
		//senario-2
		//primitive type to sttring type 
		//int,doublel,char----->string 
		
		int a=10;
		double d=10.5;
		char c='A';
		boolean bool=true;
		
		
       String s=String.valueOf(a);
       System.out.println(s);
		
		
		s=String.valueOf(d);
		System.out.println(s);
		
		s=String.valueOf(c);
		System.out.println(s);
		
		
		
		
		
		
		
		
		
		
	}

}
