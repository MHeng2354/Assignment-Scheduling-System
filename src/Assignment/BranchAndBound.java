package Assignment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class BranchAndBound extends AbstractAssignmentSequencing {

	@Override
	public String getAlgorithmName() {
		return "BranchAndBound";
	}

	@Override
	public void scheduleAssignments(List<Assignment> assignments) {
		reset();
		if (assignments == null || assignments.isEmpty()) {
			return;
		}

		List<Assignment> sortedAssignments = new ArrayList<>(assignments);

		Collections.sort(sortedAssignments, new AssignmentComparator());

		int maxDeadline = 0;
		for (Assignment a : sortedAssignments) {
		    if (a.getDuration() > maxDeadline) {
		        maxDeadline = a.getDuration();
		    }
		}

		PriorityQueue<Node> pq = new PriorityQueue<>(new NodeComparator());

		boolean[] occupiedSlots = new boolean[maxDeadline + 1];
		int rootBound = calculateUpperBound(sortedAssignments, occupiedSlots, 0);
		Node root = new Node(-1, -1, occupiedSlots, new ArrayList<>(), null, 0, rootBound);
		pq.add(root);

		int bestProfit = 0;
		List<Assignment> bestSelected = new ArrayList<>();

		while (!pq.isEmpty()) {
			Node currentNode = pq.poll();

			if (currentNode.getUpperBound() <= bestProfit) {
				break;
			}

			int assignmentIndex = currentNode.getAssignmentIndex() + 1;
			if (assignmentIndex == sortedAssignments.size()) {
				if (currentNode.getCurrentProfit() > bestProfit) {
					bestProfit = currentNode.getCurrentProfit();
					bestSelected = new ArrayList<>(currentNode.getSelectedAssignments());
				}
				continue;
			}

			Assignment currentAssignment = sortedAssignments.get(assignmentIndex);
			int deadline = Math.min(currentAssignment.getDuration(), maxDeadline);
			int availableSlot = findAvailableSlot(deadline, currentNode.getOccupiedSlots());

			if (availableSlot > 0) {
				boolean[] newOccupiedSlots = Arrays.copyOf(currentNode.getOccupiedSlots(),
						currentNode.getOccupiedSlots().length);
				newOccupiedSlots[availableSlot] = true;
				List<Assignment> newSelected = new ArrayList<>(currentNode.getSelectedAssignments());
				newSelected.add(currentAssignment);
				int newProfit = currentNode.getCurrentProfit() + currentAssignment.getMarks();
				int newBound = newProfit
						+ calculateUpperBound(sortedAssignments, newOccupiedSlots, assignmentIndex + 1);
				if (newBound > bestProfit) {
					pq.add(new Node(assignmentIndex, assignmentIndex, newOccupiedSlots, newSelected, currentNode,
							newProfit, newBound));
				}
			}

			int skipUpperBound = currentNode.getCurrentProfit()
					+ calculateUpperBound(sortedAssignments, currentNode.getOccupiedSlots(), assignmentIndex + 1);
			if (skipUpperBound > bestProfit) {
				boolean[] skipOccupiedSlots = Arrays.copyOf(currentNode.getOccupiedSlots(),
						currentNode.getOccupiedSlots().length);
				List<Assignment> skipSelected = new ArrayList<>(currentNode.getSelectedAssignments());
				pq.add(new Node(assignmentIndex, -1, skipOccupiedSlots, skipSelected, currentNode,
						currentNode.getCurrentProfit(), skipUpperBound));
			}
		}

		selectedAssignments.addAll(bestSelected);
		totalMarks = bestProfit;

		for (Assignment assignment : assignments) {
			if (!selectedAssignments.contains(assignment)) {
				unselectedAssignments.add(assignment);
			}
		}
	}

	private int calculateUpperBound(List<Assignment> sortedAssignments, boolean[] occupiedSlots, int startIndex) {
		boolean[] availableSlots = Arrays.copyOf(occupiedSlots, occupiedSlots.length);
		int upperBound = 0;

		for (int i = startIndex; i < sortedAssignments.size(); i++) {
			Assignment assignment = sortedAssignments.get(i);
			int deadline = Math.min(assignment.getDuration(), occupiedSlots.length - 1);
			int slot = findAvailableSlot(deadline, availableSlots);
			if (slot > 0) {
				availableSlots[slot] = true;
				upperBound += assignment.getMarks();
			}
		}

		return upperBound;
	}

	private int findAvailableSlot(int deadline, boolean[] slots) {
		for (int s = deadline; s > 0; s--) {
			if (!slots[s]) {
				return s;
			}
		}
		return 0;
	}

	private static class Node {
		private final int assignmentIndex;
		private final boolean[] occupiedSlots;
		private final List<Assignment> selectedAssignments;
		private final int currentProfit;
		private final int upperBound;

		public Node(int assignmentIndex, int slotIndex, boolean[] occupiedSlots, List<Assignment> selectedAssignments,
				Node parent, int currentProfit, int upperBound) {
			this.assignmentIndex = assignmentIndex;
			this.occupiedSlots = occupiedSlots;
			this.selectedAssignments = selectedAssignments;
			this.currentProfit = currentProfit;
			this.upperBound = upperBound;
		}

		public int getAssignmentIndex() {
			return assignmentIndex;
		}

		public int getCurrentProfit() {
			return currentProfit;
		}

		public int getUpperBound() {
			return upperBound;
		}

		public boolean[] getOccupiedSlots() {
			return occupiedSlots;
		}

		public List<Assignment> getSelectedAssignments() {
			return selectedAssignments;
		}
	}
	
	//custom comparators
	private static class AssignmentComparator implements Comparator<Assignment> {
	    @Override
	    public int compare(Assignment a1, Assignment a2) {
	        return a2.getMarks() - a1.getMarks(); // descending
	    }
	}
	
	private static class NodeComparator implements Comparator<Node> {
	    @Override
	    public int compare(Node n1, Node n2) {
	        return n2.getUpperBound() - n1.getUpperBound(); // descending
	    }
	}
}