package Assignment;
 
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
 
public class GreedyMethod extends AbstractAssignmentSequencing {
 
	@Override
	public String getAlgorithmName() {
		return "GreedyMethod";
	}
 
	@Override
	public void scheduleAssignments(List<Assignment> assignments) {
		reset();
 
		if (assignments == null || assignments.isEmpty()) {
			return;
		}
 
		List<Assignment> sorted = new ArrayList<>(assignments);
		sorted.sort(Comparator.comparingInt(Assignment::getMarks).reversed());
 
		int maxDeadline = 0;
		for (Assignment a : sorted) {
			if (a.getDuration() > maxDeadline) {
				maxDeadline = a.getDuration();
			}
		}
 
		if (maxDeadline <= 0) {
			unselectedAssignments.addAll(assignments);
			return;
		}
 
		Assignment[] timetable = new Assignment[maxDeadline + 1];
 
		for (Assignment job : sorted) {
			boolean placed = false;
 

			for (int day = job.getDuration(); day >= 1; day--) {
				if (timetable[day] == null) {   
					timetable[day] = job;       
					placed = true;
					break;
				}
			}
 
			if (!placed) {
				unselectedAssignments.add(job);
			}
		}
 
		for (int day = 1; day <= maxDeadline; day++) {
		    if (timetable[day] != null) {
		        selectedAssignments.add(timetable[day]);
		        totalMarks += timetable[day].getMarks();
		    }
		}
		selectedAssignments.sort(Comparator.comparingInt(Assignment::getMarks).reversed());
	}
}