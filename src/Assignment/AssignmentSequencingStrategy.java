package Assignment;

import java.util.List;

public interface AssignmentSequencingStrategy {

	void scheduleAssignments(List<Assignment> assignments);

	String getAlgorithmName();

	void displayResults();
}