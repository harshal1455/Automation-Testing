package CoreJavaweek1;

public class studentdata  {
	
	
	//data
	int id = 101;
	String name ;
	
	 /* class is collection of simiiar object */
	
	
	
	
	//Function-business logic 
	public void display ()
	
	{
		System.out.println("Student id is:");
		System.out.println("Student name is:");
	}
	
	
	
	
	
	

	public static void main(String[] args) {
		// Entry point---->Exceution 
		
		
		/* To access anything from class create object 
		 * 
		 */
		Studentdata s1 = new Studentdata();

		
		s1.id=101;
		s1.name="Harshal";
		s1.display();
		
		

	}

}
