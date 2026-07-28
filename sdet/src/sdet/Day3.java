package sdet;
//operators
public class Day3 {

	    public static void main(String[] args) {

	        int a = 20;
	        int b = 10;

	        System.out.println("Addition: " + (a + b));
	        System.out.println("Subtraction: " + (a - b));
	        System.out.println("Multiplication: " + (a * b));
	        System.out.println("Division: " + (a / b));
	        System.out.println("Remainder: " + (a % b));

	    //Increment operator
	        int number = 5;

	        
	        number++;

	        System.out.println(number);
	        
	        // Decrement
	        int decrement = 5;

	        decrement--;

	        System.out.println(decrement);
	        	
	        //relational ( comparsion ) operator
	        int age = 25;

	        System.out.println(age == 25);
	        System.out.println(age > 18);
	        System.out.println(age < 18);
	        System.out.println(age != 30);
	        
	        
	        //logical opertaor 
	        
	        int agel = 25;
	        boolean hasID = true;

	        System.out.println(agel >= 18 && hasID);
	        
	        
	        //or opertor 
	        
	        int marks = 40;

	        System.out.println(marks >= 35 || marks == 0);
	        
	        
	        //not operator
	        boolean isRainy = false;

	        System.out.println(!isRainy);
	        
	        
	        //real life eg in selenium
	        //In Selenium, you'll often write conditions like this to verify application behaviour.
	        // Is "admin123" equal to "admin123" and Is "admin" equal to "admin" hence returns true.
	        String username = "admin";
	        String password = "admin123";

	        System.out.println(username.equals("admin") && password.equals("admin123"));
	}
}
