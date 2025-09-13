package day14;



	class A
	{
		int a=100;
	void display()
	{
		System.out.println(a);
	}
	}
	
	class B extends A   //(extends A-it means that all the data of class A is in class b)
	{
	int b=200;
	void show()
	{
		System.out.println(b);
	}
	}

	class C extends B
	{
		int c=300;
		void type ()
		
		{
			System.out.println(c);
		}	
	}
	
	
	public class inheritancetypes {
	public static void main(String[] args) {
		
    /* B bobj=new B();
		
		System.out.println(bobj.a);
		System.out.println(bobj.b);
		
		bobj.display();
		bobj.show();*/
		
		C bobj=new C();
		
		bobj.a=100;
		bobj.b=200;
		bobj.c=300;
		
		bobj.display();
		bobj.show();
	    bobj.type();
		
		
		
		
		
	}

}
