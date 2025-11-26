// Jabari D. Buchanan-Rashid

public class Coffee {
	// Instance Variables
	private String name;
	private int caffeineContent;
	
	// Default Constructor
	public Coffee() {
		name = "none";
		caffeineContent = 50;
	}
	
	// Get the coffee name
	public String getName() {
		return name;
	}
	
	// Get the caffeine content 
	public int getCaffeineContent() {
		return caffeineContent;
	}
	
	// Sets the coffee name
	public void setName(String name) {
		this.name = name;
	}
	
	// sets caffeine content between 50-300 mg
	public void setCaffeineContent(int caffeineContent) {
		if(caffeineContent >= 50 && caffeineContent <= 300) {
			this.caffeineContent = caffeineContent;
		} else {
			System.out.println("Invalid amount of caffeine mgs enter! Must be between between 50-300! Exiting the Program!");
			System.exit(0);
		}
		
	}
	
	// RiskyAmount method
	public double riskyAmount() {
		return 180.0 / ((caffeineContent / 100.0) * 6.0);
	}
}
