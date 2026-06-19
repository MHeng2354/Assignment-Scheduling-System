package Assignment;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Assignment {
	private String id;
	private String description;
	private LocalDate startDate;
	private LocalDate endDate;
	private int marks;
	private int duration;

	public Assignment(String id, String desc, LocalDate start, LocalDate end,
			int marks) {
		this.id = id;
		this.description = desc;
		this.startDate = start;
		this.endDate = end;
		this.marks = marks;
		calculateDuration();
	}

	private void calculateDuration() {
		this.duration = (int) ChronoUnit.DAYS.between(startDate, endDate);
	}

	// Getter and Setter methods
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	public int getDuration() {
		return duration;
	}

	@Override
	public String toString() {
		return String.format("%-5s | %-20s | %-12s | %-12s | %-14d | %5d", id, description, startDate, endDate,
				duration,
				marks);
	}
}