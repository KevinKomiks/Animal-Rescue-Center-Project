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
	/*
	 * Name: Kevin Gankhuyag
	 * Class: CS1050
	 * Description: Animal Rescue Center Analysis - Iteration 02
	 */

	public static void main(String[] args)
	{
		String fileName = "rescue3.txt";
		try {
			//constructing the rescue center
		RescueCenter center = new RescueCenter("Happy Tails Rescue", 5);
			//adding animals from file to rescue center
		rescueSetUp(fileName, center);
			//displaying the animals
		displayProgramSummary(center);
			//displaying the analysis and the writing to file
		runAnalysis(center);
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
		// reads the animals name, species, weight and daily food from text file
		while (fileScanner.hasNext()) {
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyFood = fileScanner.nextDouble();
			//constructs and adds the animal using the read attributes
			Animal animal = new Animal(name, species, weight, dailyFood);
			rescue.addAnimal(animal);
		} // end loop
		fileScanner.close();
	}// end rescueCenterSetUp

	public static void displayProgramSummary(RescueCenter rescue) {
		//prints rescue center summary and animals inside
		rescue.displayAnimalResults();
	}//end display ProgramSummary
	
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException {
		//prints the analysis and writes to file
		//prints Rescue Center Food Analysis
				System.out.printf("========== %s Food Analysis ==========\n", rescue.getRescueName());
				System.out.printf("Total number of animals: %d\n", rescue.getAnimalCount());
				System.out.printf("Total weekly food required: %.2f cups\n", rescue.calculateTotalWeeklyFood());
				System.out.printf("Average daily food amount: %.2f cups\n", rescue.calculateAverageDailyFood());
				rescue.displayAnimalsAtOrAboveAverageDailyFood();
				System.out.printf("========================================");
		rescue.writeAnimalsToFile("RescueCenterOutput.txt");
	}//end runAnalysis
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
		// returns the string value based on weight value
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
	{ // prints the animal summary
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
		} // if current animals in rescue center the same as max, it prints that the rescue center is full
		else System.out.printf("%s is full. Can't add %s\n", rescueName, animal.getAnimalName());
	}//end add animal
	
	public double calculateTotalWeeklyFood() {
		// adds all the weekly food from each animal and returns the value
		double currentTotalWeekly = 0;
		for(int index = 0; index < animalCount; index++) {
			currentTotalWeekly += animals[index].calculateWeeklyFood();
		}//end for loop
		return currentTotalWeekly;
	}//end calculateTotalWeeklyFood
	
	public double calculateAverageDailyFood() {
		//adds all the daily food from animals and divides it by the current amount of animals in the rescue center and returns the value
		double sum = 0;
		for(int index = 0; index < animalCount; index++) {
			sum += animals[index].getDailyFoodAmount();
		}//end for loop
		return sum/animalCount;
	}//end calculateAverageDailyFood method
	
	public void displayAnimalsAtOrAboveAverageDailyFood() {
		// displays animals that are above the average daily food amount
		System.out.println("Animals at or the Above Daily Food Amount:");
		for(int index = 0; index < animalCount; index++) {
			if (animals[index].getDailyFoodAmount() >= calculateAverageDailyFood()) {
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
	}//end displayAnimalResults
	
	public void writeAnimalsToFile(String fileName) throws FileNotFoundException {	
		//making a file to print analysis
		File fileOutput = new File(fileName);
		PrintWriter writer = new PrintWriter(fileOutput);
		//printing summary to file
		writer.printf("========== %s Summary ==========\n\n", rescueName);
		writer.printf("Rescue Name: %s\n", rescueName);
		writer.printf("Maximum number of animals: %d\n", animals.length);
		writer.printf("Current number of animals: %d\n\n", animalCount);
		//loop for printing each variable per animal
		for(int index = 0; index < animalCount; index++) {
		writer.printf("Name: %s\n", animals[index].getAnimalName());
		writer.printf("Species: %s\n", animals[index].getSpecies());
		writer.printf("Weight: %.1f lbs\n", animals[index].getWeight());
		writer.printf("Weight Category: %s\n", animals[index].determineWeightCategory());
		writer.printf("Daily food amount: %.2f cups\n", animals[index].getDailyFoodAmount());
		writer.printf("Weekly food amount: %.2f cups\n", animals[index].calculateWeeklyFood());
		writer.printf("----------------------------------------\n");
		}//end loop
		//printing analysis to file
		writer.printf("========== %s Food Analysis ==========\n", rescueName);
		writer.printf("Total number of animals: %d\n", animalCount);
		writer.printf("Total weekly food required: %.2f cups\n", calculateTotalWeeklyFood());
		writer.printf("Average daily food amount: %.2f cups\n", calculateAverageDailyFood());
		writer.printf("Animals at or Above the Daily Food Amount:\n");
		for(int index = 0; index < animalCount; index++) {
			if (animals[index].getDailyFoodAmount() >= calculateAverageDailyFood()) {
				writer.printf("%s: %.2f\n",animals[index].getAnimalName(), animals[index].getDailyFoodAmount());
			}//end if
		}//end loop
		writer.printf("=======================================");
		writer.close();
		// shows where the written file is
		System.out.println("\nResults written to file:\n " + fileOutput.getAbsolutePath());
	}//end writeAnimalsToFile method
	
}//end RescueCenter class
