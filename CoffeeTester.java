// Jabari D. Buchanan-Rashid

import java.util.Scanner;

public class CoffeeTester {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		// Two Coffee objects 
		Coffee coffee1 = new Coffee();
		Coffee coffee2 = new Coffee();
		
		System.out.println("Welcome to coffee Hour!!!");
		
		// Get first coffee name from user
		System.out.println("What's the name of the first coffee?");
		coffee1.setName(scanner.nextLine());
		
		// Get first coffee caffeine content from user.
		System.out.println("What's the caffeine content?");
		coffee1.setCaffeineContent(scanner.nextInt());
		scanner.nextLine();
		
		// Get second coffee name from user
		System.out.println("What's the name of the second coffee?");
		coffee2.setName(scanner.nextLine());
		
		// Get second coffee caffeine content from user
		System.out.println("What's the caffeine content?");
		coffee2.setCaffeineContent(scanner.nextInt());
		
		// Output the risky cup calculation for both coffees
		System.out.println("It would take " + coffee1.riskyAmount() + " cups of " + coffee1.getName() + " before it's dangerous to drink more.");
		
		System.out.println("It would take " + coffee2.riskyAmount() + " cups of " + coffee2.getName() + " before it's dangerous to drink more.");
		
		scanner.close();
	}

}
