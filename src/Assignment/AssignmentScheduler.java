package Assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AssignmentScheduler {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		List<Assignment> assignments = new ArrayList<>();
		DataLoader dataLoader = new DataLoader();
		
		boolean cond = true;

		while(cond) {
			System.out.println("Assignment Sequencing Problem");
			System.out.println("1. Read data from file");
			System.out.println("2. Generate random data");
			System.out.print("Choose option: ");
			
			int choice = scanner.nextInt();
			scanner.nextLine();

			switch (choice) {
				case 1:
					cond = false;
					assignments = dataLoader.readFromFile("src/Assignment/assignments.txt");
					break;
				case 2:
					cond = false;
					System.out.print("\nEnter number of assignments: ");
					int num = scanner.nextInt();
					System.out.print("Enter min marks: ");
					int minMarks = scanner.nextInt();
					System.out.print("Enter max marks: ");
					int maxMarks = scanner.nextInt();
					System.out.print("Enter min duration (days): ");
					int minDuration = scanner.nextInt();
					System.out.print("Enter max duration (days): ");
					int maxDuration = scanner.nextInt();
					assignments = dataLoader.generateRandom(num, minMarks, maxMarks, minDuration, maxDuration);
					break;
				default:
					cond = true;
					System.out.println("Invalid choice");
					break;
			}
		}
			
		System.out.println("\nAvailable Algorithms:");
		System.out.println("1. Brute Force");
		System.out.println("2. Greedy Method");
		System.out.println("3. Branch and Bound");
		System.out.println("4. Task Priority Scheduling");
		System.out.print("Choose algorithm: ");
		int algoChoice = scanner.nextInt();

		AbstractAssignmentSequencing strategy = null;

		switch (algoChoice) {
			case 1:
				strategy = new BruteForce();
				break;
			case 2:
				strategy = new GreedyMethod();
				break;
			case 3:
				strategy = new BranchAndBound();
				break;
			case 4:
				strategy = new TaskPriorityScheduling();
				break;
			default:
				System.out.println("Invalid choice");
				scanner.close();
				return;
		}
		
		strategy.scheduleAssignments(assignments);
		System.out.println("\nChoosen Algorithm:");
		System.out.println(strategy.getAlgorithmName());
		strategy.displayResults();

		scanner.close();
	}
}