package CoreJavaweek1;

public class Wrapperdemo {

	public static void main(String[] args)
	
	{
		//object to primitive =unboxing
		
		
		Integer i=2347;
		int A=i;
		System.out.println("Integer to int conversion:"+A);

		
		//primitive to object=autoboxing 
		
		int x=100;//primitive 
		Integer i2=Integer.valueOf(x);
		System.out.println("Primitive to wrapper:Autoboxing:"+i2);
		
		System.out.println("-------------");
		
		String s1="100";
		
		System.out.println(s1+100);//100100
		
		//string---->int
		
	int num=Integer.parseInt(s1);//number format exception 
	System.out.println(num+100);//200
	
	String s2="33.12";//string
	System.out.println("s2+10.12");//
	
	double d1=Double.parseDouble(s2);
	System.out.println("d1+10.12");
	
	// string is the collection characters 
	// charAT (index) returns to  single char 
	
	//
	
	String s3="A";
	// string to character
	
	char ch=s3.charAt(0);

	
	System.out.println(ch);
	
	
	// primitive to string value 
	
	int y=100;
	System.out.println(y+100);//200
	String ss1=String.valueOf(y);
	
	System.out.println(ss1+100);//100100

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
		
		
		
		
	}

}
