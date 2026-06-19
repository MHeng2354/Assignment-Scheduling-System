package Assignment;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class TaskPriorityScheduling extends AbstractAssignmentSequencing {


    private double priorityScore(Assignment a) { // calculates priority score based on marks and duration
        return (double) a.getMarks() / a.getDuration();
    }
    
    private boolean isInvalidInput(List<Assignment> assignments) {
        return assignments == null || assignments.isEmpty();
    }


    @Override
    public String getAlgorithmName() {
        return "Task Priority Scheduling (Weighted)";
    }

    @Override
    public void scheduleAssignments(List<Assignment> assignments) {
        reset();

        if (isInvalidInput(assignments)) {
            System.out.println("No assignments to be scheduled.");
            return;
        }

        List<Assignment> sortedByDeadline = new ArrayList<>(assignments); //copy of ori list to sort by deadline
        sortedByDeadline.sort(Comparator.comparingInt(Assignment::getDuration)); // sort by duration (deadline) in ascending order

        PriorityQueue<Assignment> minHeap = new PriorityQueue<>( 
            Comparator.comparingDouble(this::priorityScore) // sorts by priority score in ascending order
        );

       
        for (Assignment current : sortedByDeadline) {
            int deadline = current.getDuration();   // number of available time slots

            if (minHeap.size() < deadline) { 
                minHeap.offer(current);

            } else if (!minHeap.isEmpty() && //replace the least priority  if current has higher priority assignment
                        priorityScore(current) > priorityScore(minHeap.peek())) {
                
                minHeap.poll(); //remove the least priority assignment
                minHeap.offer(current);
            }
        }

        selectedAssignments.addAll(minHeap); 

        for (Assignment a : selectedAssignments) {
            totalMarks += a.getMarks(); // calculate total marks of selected assignments
        }

        for (Assignment a : assignments) { // unselected assignments 
            if (!selectedAssignments.contains(a)) { 
                unselectedAssignments.add(a);
            }
        }
    }
}