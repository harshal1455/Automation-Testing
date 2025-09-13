package CoreJavaweek1;

public class Conditionaloperator {
	
	public static void main (String []args) {
		
		//:,?
		
		int a=50; int b=100;
		
		int x=(a>b)? a:b;
		System.out.println(x); // if this value is true then the value of A will be assinged to X
		// IF Expression is false then (b) will be assinged to it 
	
		int X=(1==1)? 100:200;
		System.out.println(X);
		
		
		// Example 3
		
		int person_age=30;
		String res=(person_age>=31)? "Eligible" : "Non egilble";
		System.out.println(res);
		
		
	}
	
	

}
