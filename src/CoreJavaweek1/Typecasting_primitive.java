package CoreJavaweek1;

public class Typecasting_primitive {

	public static void main(String[] args) 
	
	{
		// Primitive to primitive casting !
		//Implicit
		//-------
		// small size---->large size
		//byte--->char--->short---->int---->long----->float----->double 
		//
		
		byte b1=127;//1byte
		int i1=b1;//4 bytes 
		System.out.println("byte to int conversion :"+i1);//127

		
		int i2=122;//4 bytes 
				float f1=i2;//4bytes
				
				
				System.out.println("int to float conversion :"+f1);
				
				char ch='z';//2 bytes 
			int x=ch;//4 bytes
			
		
			System.out.println("char to int conversion :"+x);// Ascii of z 122
			
			
			//Explicit casting-manaul conversion with casting operators 
			
			//large size to small size 
			//
			//double--->float--->long--->int---->short--->char---->byte 
			
			long l1=9999999999L;//8 bytes
			int a=(int)l1;
			
			System.out.println("long to int conversion:"+a);
			
			
			
			double d1=3452.2452;//8 bytes 
			
			int b=(int)d1;//4 bytes
			
			System.out.println("double to int conversion:"+b);
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
		
	}

}
