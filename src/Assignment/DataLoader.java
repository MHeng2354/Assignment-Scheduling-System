package Assignment;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class DataLoader {
	public List<Assignment> readFromFile(String filePath) {

	    List<Assignment> assignments = new ArrayList<>();

	    try (Scanner fileScanner = new Scanner(new File(filePath))) {

	        int lineNumber = 0;

	        while (fileScanner.hasNextLine()) {
	            lineNumber++;
	            String line = fileScanner.nextLine().trim();

	            // Skip empty lines
	            if (line.isEmpty()) continue;

	            String[] parts = line.split(",");

	            if (parts.length != 5) {
	                System.out.println("Invalid format at line " + lineNumber);
	                continue;
	            }

	            try {
	                String id = parts[0].trim();
	                String desc = parts[1].trim();
	                LocalDate start = LocalDate.parse(parts[2].trim());
	                LocalDate end = LocalDate.parse(parts[3].trim());
	                int marks = Integer.parseInt(parts[4].trim());

	                // Validate date logic
	                if (end.isBefore(start)) {
	                    System.out.println("Invalid date at line " + lineNumber);
	                    continue;
	                }

	                assignments.add(new Assignment(id, desc, start, end, marks));

	            } catch (Exception e) {
	                System.out.println("Error parsing line " + lineNumber + ": " + line);
	            }
	        }

	    } catch (FileNotFoundException e) {
	        System.out.println("File not found: " + filePath);
	    }

	    return assignments;
    }

    public List<Assignment> generateRandom(int num, int minMarks, int maxMarks, int minDuration,
            int maxDuration) {
        List<Assignment> assignments = new ArrayList<>();
		Random random = new Random();
		LocalDate startDate = LocalDate.now();
		for (int i = 1; i <= num; i++) {
			String id = "A" + i;
			String desc = "Assignment " + i;
			int marks = random.nextInt(maxMarks - minMarks + 1) + minMarks;
			int duration = random.nextInt(maxDuration - minDuration + 1) + minDuration;
			LocalDate endDate = startDate.plusDays(duration);
			assignments.add(new Assignment(id, desc, startDate, endDate, marks));
		}
		return assignments;
    }
}