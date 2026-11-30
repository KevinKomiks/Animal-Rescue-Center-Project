/**
 * 
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;
/**
 * 
 */
public class Iteration_02
{

	/**
	 * @param args
	 *            Implement and Test the Animal Class Implement and Test the
	 *            RescueCenter Class
	 */

	public static void main(String[] args)
	{
		String fileName = "Animals1.txt";
		try {
			//testing
		RescueCenter center = new RescueCenter("Average Rescue Center", 4);
		rescueSetUp(fileName, center);
		runAnalysis(center);
		center.writeAnimalsToFile("RescueCenterOutput.txt");
		//end of testing
		} catch(FileNotFoundException exception) {
			System.out.println("Error: Unable to find file " + fileName);
		} // prints an error if it cannot read the file with the given name
	}// end main
	
	public static void rescueSetUp(String fileName, RescueCenter rescue) throws FileNotFoundException
	{
		// constructing the file and scanner
		File inputFileName = new File(fileName);
		Scanner fileScanner = new Scanner(inputFileName);
		System.out.printf("Reading file: %s\n", fileName);
		// reads the animals name. species, weight and daily food from text file
		while (fileScanner.hasNext()) {
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyFood = fileScanner.nextDouble();
			Animal animal = new Animal(name, species, weight, dailyFood);
			rescue.addAnimal(animal);
		} // end loop
		fileScanner.close();
	}// end rescueCenterSetUp

	public static void runAnalysis(RescueCenter rescue) {
		rescue.displayAnimalResults();//finish display animal results method in rescue center class first you dingdong
	}//end display ProgramSummary
}// end class

class Animal
{
	// instance variables
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;
//-----------------------------------------------------------------------
	// constructor
	public Animal(String name, String species, double weight,
			double dailyFoodAmount)
	{
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;
	}// end constructor
//------------------------------------------------------------------------
	// methods start here
	public String getAnimalName()
	{
		return name;
	}// end method getAnimalName
	
	public String getSpecies()
	{
		return species;
	}// end getSpecies method
	
	public double getWeight()
	{
		return weight;
	}// end getWeight method
	
	public double getDailyFoodAmount()
	{
		return dailyFoodAmount;
	}// end method getDailyFoodAmount
	
	public double calculateWeeklyFood()
	{
		return dailyFoodAmount * 7;
	}// end method calculateWeeklyFood
	
	public String determineWeightCategory() {
		String weightCategory;
		if (weight >= 100)
		{
			weightCategory = "Extra Large";
		} else if (weight >= 50)
		{
			weightCategory = "Large";
		} else if (weight >= 20)
		{
			weightCategory = "Medium";
		} else
		{
			weightCategory = "Small";
		}
		return weightCategory;
	}//end method determineWeightCategory
	
	public void displayAnimalAnalysis()
	{
		System.out.println("---------- Animal Summary ----------");
		System.out.printf("Animal name: %s\n", name);
		System.out.printf("Weight: %.2f lbs\n", weight);
		System.out.printf("Weight Category: %s\n", determineWeightCategory() );
		System.out.printf("Daily Food Amount: %.2f lbs\n", dailyFoodAmount);
		System.out.printf("Weekly Food Amount: %.2f lbs\n", calculateWeeklyFood());
	} // end displayAnimalSummary method
}// end Animal class


class RescueCenter {
	//instance variables
	private String rescueName;
	private Animal[] animals;
	private int animalCount;
	
//--------------------------------------------------------------
	
	//constructor
	public RescueCenter(String rescueName, int maxAnimals) {
		this.rescueName = rescueName;
		animals = new Animal[maxAnimals];
		animalCount = 0;
	
	}//end RescueCenter
//--------------------------------------------------------------
	
	//methods
	public String getRescueName() {
		return rescueName;
	}//end getRescueName
	
	public int getAnimalCount() {
		return animalCount;
	}//end getAnimalCount
	
	public void addAnimal(Animal animal) {
		if (animalCount < animals.length) {
		animals[animalCount] = animal;
		animalCount++;
		}
		else System.out.printf("%s is full. Can't add %s\n", rescueName, animal.getAnimalName());
	}//end add animal
	
	public double calculateTotalWeeklyFood() {
		double currentTotalWeekly = 0;
		for(int index = 0; index < animalCount; index++) {
			currentTotalWeekly += animals[index].calculateWeeklyFood();
		}//end for loop
		return currentTotalWeekly;
	}//end calculateTotalWeeklyFood
	
	public double calculateAverageDailyFood() {
		double sum = 0;
		for(int index = 0; index < animalCount; index++) {
			sum += animals[index].getDailyFoodAmount();
		}//end for loop
		return sum/animalCount;
	}//end calculateAverageDailyFood method
	
	public void displayAnimalsAtOrAboveAverageDailyFood(double average) {
		System.out.println("Animals at or Above Daily Food Amount:");
		for(int index = 0; index < animalCount; index++) {
			if (animals[index].getDailyFoodAmount() >= average) {
				System.out.printf("%s: %.2f\n",animals[index].getAnimalName(), animals[index].getDailyFoodAmount());
			}//end if
		}//end loop
	}//end displayAnimalsAtOrAboveAverageDailyFood method
	
	public void displayAnimalResults() {
		//prints Rescue Center Summary
		System.out.printf("========== %s Summary ==========\n\n", rescueName);
		System.out.printf("Rescue Name: %s\n", rescueName);
		System.out.printf("Maximum number of animals: %d\n", animals.length);
		System.out.printf("Current number of animals: %d\n\n", animalCount);
		//loop for printing each variable per animal
		for(int index = 0; index < animalCount; index++) {
			System.out.printf("Name: %s\n", animals[index].getAnimalName());
			System.out.printf("Species: %s\n", animals[index].getSpecies());
			System.out.printf("Weight: %.1f lbs\n", animals[index].getWeight());
			System.out.printf("Weight Category: %s\n", animals[index].determineWeightCategory());
			System.out.printf("Daily food amount: %.2f cups\n", animals[index].getDailyFoodAmount());
			System.out.printf("Weekly food amount: %.2f cups\n", animals[index].calculateWeeklyFood());
			System.out.printf("----------------------------------------\n");
		}//end loop
		//prints Rescue Center Food Analysis
		System.out.printf("========== %s Food Analysis ==========\n", rescueName);
		System.out.printf("Total number of animals: %d\n", animalCount);
		System.out.printf("Total weekly food required: %.2f cups\n", calculateTotalWeeklyFood());
		System.out.printf("Average daily food amount: %.2f cups\n", calculateAverageDailyFood());
		displayAnimalsAtOrAboveAverageDailyFood(calculateAverageDailyFood());
		System.out.printf("========================================");
	}//end displayAnimalResults
	
	public void writeAnimalsToFile(String fileName) throws FileNotFoundException {
		//making a file to print results
		File fileOutput = new File(fileName);
		PrintWriter writer = new PrintWriter(fileOutput);
		//printing analysis
		writer.printf("test");
		writer.printf("========== %s Food Analysis ==========\n", rescueName);
		writer.printf("Total number of animals: %d\n", animalCount);
		writer.printf("Total weekly food required: %.2f cups\n", calculateTotalWeeklyFood());
		writer.printf("Average daily food amount: %.2f cups\n", calculateAverageDailyFood());
		writer.printf("Animals at or Above Daily Food Amount:\n");
		for(int index = 0; index < animalCount; index++) {
			if (animals[index].getDailyFoodAmount() >= calculateAverageDailyFood()) {
				writer.printf("%s: %.2f\n",animals[index].getAnimalName(), animals[index].getDailyFoodAmount());
			}//end if
		}//end loop
		writer.printf("=======================================");
		writer.close();
		// confirms that it printed and shows where the written file is
		System.out.println("\nResults written to file:\n " + fileOutput.getAbsolutePath());
	}//end writeAnimalsToFile method
	
}//end RescueCenter class
