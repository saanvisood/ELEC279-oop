// Student name: Saanvi Sood
// Student number: 20459726
// Submission date: 13/02/2026
// Course code: ELEC 279

package PersonAndDate;

import java.util.Scanner;
import java.util.Random;

public class GuessMaster {
	private int numberOfCandidateEntities;
	private static Entity[] entities;
	private static int totalEntities;
	
	public GuessMaster() 
	{	
		// Setting maximum no of candidates to 100
		numberOfCandidateEntities = 100;
		entities = new Entity[numberOfCandidateEntities];
		totalEntities = 0;
	}
	
	public GuessMaster(int numberOfCandidateEntities)
	{
		this.numberOfCandidateEntities = numberOfCandidateEntities;
		entities = new Entity[numberOfCandidateEntities];
		totalEntities = 0;
	}
	
	public void addEntity(Entity entity)
	{
		// Checks if maximum no of candidates have been added
		if (totalEntities != numberOfCandidateEntities) {
			entities[totalEntities] = entity;
			totalEntities++;
		} else {
			System.out.println("Maximum entities added");
		}
	}
	
	public static void playGame(Entity entity) 
	{
		// Stores player's most recently guessed date
		Date guessedDate = new Date();
		
		Scanner sc = new Scanner(System.in); 
		
		System.out.println("Welcome to Guess Master! You will be attempting to guess the birth date of " + entity.getName());
		System.out.println("Guess a date in the format mm/dd/yyyy, or type 'quit' or 'exit' to leave the game.");
		
		do
		{
			String input = sc.nextLine();
			// Checks if player wants to quit the game
			if (input.equalsIgnoreCase("quit") || input.equalsIgnoreCase("exit")) {
				System.out.println("Quitting game...");
				System.out.println("Starting new game...");
				playGame();
				System.exit(0);
			} else {
				// Checks whether input format is correct (mm/dd/yyyy)
				if (input.length() == 10 && input.replace("/", "").length() == 8) {
					try {
						// Checks if input is 8 [numerical] characters + 2 slashes
						Integer.parseInt(input.replace("/", ""));

						// Updates guessedDate if input passes verification
						guessedDate = new Date(input);

						// If dates are not equal
						if (guessedDate.equals(entity.getBirthday()) == true) {

						// If guessedDate is too early
						} else if (guessedDate.precedes(entity.getBirthday())) {
							System.out.println("Incorrect. Try a later date.");

						// If guessedDate is too late (only other case)
						} else {
							System.out.println("Incorrect. Try an earlier date.");
						}
					// Prompt user to re-enter date if format is incorrect
					} catch (NumberFormatException e) {
						System.out.println("Print format is incorrect. Format should look like mm/dd/yyyy.");
						System.out.println("Try again.");
					}
				} else {
					System.out.println("Print format is incorrect. Format should look like mm/dd/yyyy.");
					System.out.println("Try again.");
				}
			}
		}
		// If both dates are equal, player wins
		while (guessedDate.equals(entity.getBirthday()) == false);
		
		System.out.println("BINGO. You got it!");
		System.out.println(entity.toString());
	}
	
	public static void playGame(int entityIndex) 
	{
		Entity tempEntity = new Entity(entities[entityIndex]);
		// Starts game with chosen entity
		playGame(tempEntity);
	}

	// Generates random entity
	public static void playGame()
	{
		Random r = new Random();
		int randomNumber = r.nextInt(totalEntities);
		
		Entity tempEntity = new Entity(entities[randomNumber]);
		playGame(tempEntity);
	}
	
	public static void main(String arg[])
	{
		Entity trudeau = new Entity("Justin Trudeau", new Date("December", 25, 1971));
		Entity dion = new Entity("Celine Dion", new Date("March", 30, 1968));
		Entity usa = new Entity("United States", new Date("July", 4, 1776));
		GuessMaster gm = new GuessMaster();
		gm.addEntity(trudeau);
		gm.addEntity(dion);
		gm.addEntity(usa);
		
		playGame();
	}
}