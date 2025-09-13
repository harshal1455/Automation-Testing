package day15;

      class test
      {
    	  final int x=100;
    	  
      }

   public class Finalkeyword {
	    
	   public static void main (String[]args) {
   

       test t=new test();
        
       t.x=200;// incorret,bcoz x is the final variable 
       System.out.println(t.x);
	   }
   }


