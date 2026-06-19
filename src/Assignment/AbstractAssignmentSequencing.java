package Assignment;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractAssignmentSequencing implements AssignmentSequencingStrategy {

	protected List<Assignment> selectedAssignments;
	protected List<Assignment> unselectedAssignments;
	protected int totalMarks;
	protected String name;

	public AbstractAssignmentSequencing() {
		selectedAssignments = new ArrayList<>();
		unselectedAssignments = new ArrayList<>();
		totalMarks = 0;
	}

	@Override
	public abstract void scheduleAssignments(List<Assignment> assignments);

	@Override
	public void displayResults() {
		System.out.println("Selected Assignments:");
		System.out.println("=".repeat(83));
		System.out.printf("%-5s | %-20s | %-12s | %-12s | %-13s | %5s%n", "ID", "Description", "Start", "End",
				"Duration(days)", "Marks");
		System.out.println("=".repeat(83));
		for (Assignment a : selectedAssignments) {
			System.out.println(a);
		}
		System.out.println("=".repeat(83));
		System.out.println("Total Selected: " + selectedAssignments.size() + " | Total Marks: " + totalMarks);

		System.out.println("\nUnselected Assignments:");
		System.out.println("=".repeat(83));
		System.out.printf("%-5s | %-20s | %-12s | %-12s | %-13s | %5s%n", "ID", "Description", "Start", "End",
				"Duration(days)", "Marks");
		System.out.println("=".repeat(83));
		for (Assignment a : unselectedAssignments) {
			System.out.println(a);
		}
		System.out.println("=".repeat(83));
		System.out.println("Total Unselected: " + unselectedAssignments.size());
	}

	@Override
	public String getAlgorithmName() {
		return name;
	}

	protected void reset() {
		selectedAssignments.clear();
		unselectedAssignments.clear();
		totalMarks = 0;
	}
}