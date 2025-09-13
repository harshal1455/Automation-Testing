package day15;

public class Animal {

	String color="white";
	
}



class dog extends Animal
{
	String color="black";
	
	void displaycolor() {
		System.out.println(super.color);
	}
	
}