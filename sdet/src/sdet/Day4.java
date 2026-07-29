package sdet;

public class Day4 {
    public static void main(String[] args) {
//if condition
	int age = 25;
	
	if (age >= 18) {
	    System.out.println("You are eligible to vote");
	}
	
	//if else 
	int age1 = 15;

	if (age1 >= 18) {
	    System.out.println("Eligible");
	} else {
	    System.out.println("Not Eligible");
	}
	
	
	//else if 
	
	int marks = 75;

	if (marks >= 90) {
	    System.out.println("Grade A");
	} else if (marks >= 75) {
	    System.out.println("Grade B");
	} else if (marks >= 50) {
	    System.out.println("Grade C");
	} else {
	    System.out.println("Fail");
	}
	
	
	//nested if
	
	int age2 = 25;
	boolean hasLicense = true;

	if (age2 >= 18) {

	    if (hasLicense) {
	        System.out.println("You can drive");
	    }

	}
	
	//if with &&
	
	String username = "admin";
	String password = "admin123";

	if (username.equals("admin") && password.equals("admin123")) {
	    System.out.println("Login Successful");
	}
	
	//if with ||
	
	int age3 = 20;
	boolean hasPermission = false;

	if (age3 >= 18 || hasPermission) {
	    System.out.println("Access Allowed");
	}
	
	// switch 
	
	int day = 2;

	switch (day) {

	    case 1:
	        System.out.println("Monday");
	        break;

	    case 2:
	        System.out.println("Tuesday");
	        break;

	    case 3:
	        System.out.println("Wednesday");
	        break;

	    default:
	        System.out.println("Invalid day");
	}
 }
	
}
