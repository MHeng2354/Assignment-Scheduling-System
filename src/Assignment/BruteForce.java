package Assignment;

import java.util.ArrayList;
import java.util.List;

// Brute Force: generates all n! permutations, picks the one with highest marks
// Time: O(n! x n)  |  Practical limit: n <= 12
public class BruteForce extends AbstractAssignmentSequencing {

	private static final int MAX_SIZE = 12; // Limit to 12 assignments for demonstration (12! = 479001600 permutations)

	private int bestMarks; // Store the best marks found across all permutations
	private List<Integer> bestIndices; // Store indices of the best permutation for final selection

	@Override
	public String getAlgorithmName() {
		return "BruteForce (Exhaustive Permutation Search)  |  O(n! x n)";
	}

	@Override
	// Generates all permutations of assignments, evaluates each, and selects the best one
	public void scheduleAssignments(List<Assignment> assignments) {
		reset();

		if (assignments == null || assignments.isEmpty()) {
			System.out.println("\n[BruteForce] No assignments provided.");
			return;
		}

		List<Assignment> workList = new ArrayList<>(assignments);
		int n = workList.size();
		// Warn and trim if too many assignments to avoid excessive computation
		if (n > MAX_SIZE) {
			System.out.println("=".repeat(65));
			System.out.println("[WARNING] BruteForce: n = " + n + " produces " + factorialStr(n) + " permutations.");
			System.out.println("          Trimmed to first " + MAX_SIZE + " assignments for demonstration.");
			System.out.println("=".repeat(65));
			workList = workList.subList(0, MAX_SIZE);
			n = MAX_SIZE;
		}
		// Find the maximum deadline to determine the size of the scheduling slots
		int maxDeadline = 0;
		for (Assignment a : workList)
			if (a.getDuration() > maxDeadline)
				maxDeadline = a.getDuration();

		bestMarks = 0;
		bestIndices = new ArrayList<>();
		// Create an array of indices to represent the current permutation of assignments
		int[] perm = new int[n];
		for (int i = 0; i < n; i++)
			perm[i] = i;

		System.out.println("[BruteForce] Generating all " + n + "! permutations...");
		permute(perm, 0, workList, maxDeadline);
		System.out.println("[BruteForce] Search complete. Best marks = " + bestMarks);
		
		for (int idx : bestIndices)
			selectedAssignments.add(workList.get(idx));

		totalMarks = bestMarks;

		for (Assignment a : assignments)
			if (!selectedAssignments.contains(a))
				unselectedAssignments.add(a);
	}

	// Recursively generate every ordering via swap-backtrack
	private void permute(int[] perm, int start, List<Assignment> assignments, int maxDeadline) {
		if (start == perm.length) { 
			evaluatePermutation(perm, assignments, maxDeadline); 
			return;
		}
		// Swap the current index with each subsequent index and recurse
		for (int i = start; i < perm.length; i++) {
			swap(perm, start, i); // Swap to create a new permutation
			permute(perm, start + 1, assignments, maxDeadline); // Recurse to generate permutations of the remaining elements
			swap(perm, start, i); // Swap back to restore original order for the next iteration
		}
	}

	// Assign each job in permutation order to the latest free slot <= deadline
	private void evaluatePermutation(int[] perm, List<Assignment> assignments, int maxDeadline) {
		boolean[] slots = new boolean[maxDeadline + 1]; 
		List<Integer> selected = new ArrayList<>(); 
		int marks = 0;
		// For each assignment in the current permutation, try to schedule it in the latest possible slot
		for (int idx : perm) {
			Assignment a = assignments.get(idx);
			int slot = findLatestFreeSlot(Math.min(a.getDuration(), maxDeadline), slots);
			if (slot > 0) {
				slots[slot] = true;
				selected.add(idx);
				marks += a.getMarks();
			}
		}
		// Update best solution if this permutation is better
		if (marks > bestMarks) {
			bestMarks = marks;
			bestIndices = new ArrayList<>(selected);
		}
	}
	// Find the latest free slot on or before the given deadline
	private int findLatestFreeSlot(int deadline, boolean[] slots) {
		for (int t = deadline; t >= 1; t--)
			if (!slots[t])
				return t;
		return 0;
	}

	private void swap(int[] arr, int i, int j) {
		int tmp = arr[i]; 
		arr[i] = arr[j];
		arr[j] = tmp;
	}

	private String factorialStr(int n) {
		long result = 1;
		for (int i = 2; i <= n; i++) {
			result *= i;
			if (result < 0)
				return "an astronomically large number"; // overflow protection for n > 20
		}
		return String.format("%,d", result);
	}
}