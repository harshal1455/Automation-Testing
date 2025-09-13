package day8;

import java.util.Arrays;

public class Stringmethods {

	public static void main(String[] args) {

		
		//length()-returns length of a string(number of character)
		
		String s="welcome";
		s.length();
		System.out.println(s.length());
		System.out.println("Welcome".length());//7
		
		// concat()-joining strings 
		String s1="welcome";
		String s2="to java ";
		String s3="Automation";
		
		System.out.println(s1+s2);// welcome tojava 
		System.out.println(s1.concat(s2));// welcome to java 
		
		System.out.println(s1+s2+s3);// welcome to java automation 
		System.out.println(s1.concat(s2).concat(s3));// welcome to java automation 
		System.out.println(s1.concat(s2+s3));// welcome to java automation 
		
		
		System.out.println("welcome"+"tojava");
		
		// trim()- remove spaces right and left 
		
		s="   welcome   ";
		System.out.println(s);// print string along with spaces 
		System.out.println("before trimming:"+s.length());
		
		System.out.println(s.trim());
		System.out.println("After trimmed:"+s.trim().length());
		
		
		// charAt()-returns character from a string based on index 
		// index starts from zero 
		
		s="welcome";
		System.out.println(s.charAt(3));
		
		
		//contains()-returns true/false 
		// checks string is part of main string or not 
		
		System.out.println(s.contains("wel"));// true 
		System.out.println(s.contains("come"));// true 
		System.out.println(s.contains("Wel"));// False w should not be capital 
		
		
		//equals(),equalsignorecase()-compare strings 
		s1="welcome";
		s2="welcome";
		System.out.println(s1==s2);// true 
		System.out.println(s1.equals(s2));	// true 
		
		
		//replace()-replace single multiple sequence of characters in a string
		
	    s="welcome to selenium java selenium python selenium c++";
	    System.out.println(s.replace('e', 'x'));
	    System.out.println(s.replace("selenium", "playwright"));// welcome to playwright 
		
		//substring ()-extract substring from the main string 
	    //starting index-0
	    // ending index-1
	    s="selenium";
	    System.out.println(s.substring(1,5));//elen
	    System.out.println(s.substring(0,3));//sel
		 
	
		//to uppercase to lowercase()
		 s="welcome";
		 System.out.println(s.toUpperCase());
		 System.out.println(s.toLowerCase());
		 
		 // split the string into the multipe dilmeter
		 s="abc@gmail.com";
		 String a[]=s.split("@");
		 System.out.println(Arrays.toString(a));//[abc,@gmail.com]
		 System.out.println(a[0]);//abc 
		 System.out.println(a[1]);// @gamil.com
		 
	// ex-1
		 String amount="$15,20,55";
		 System.out.println(amount.replace("$",""));
		 System.out.println(amount.replace("$","").replace(",",""));
		 

		
		
		
		
		
		

	}

}
