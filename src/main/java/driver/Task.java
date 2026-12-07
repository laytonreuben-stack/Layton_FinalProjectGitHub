/*
* Reuben Layton
* CIS171
* Date: Monday Dec. 7th
* OS: MacOS
* IDE: IntelliJ IDEA
* Program Description:
* Academic Honesty: I attest that this is my original work.
* I have not used unauthorized source code, either modified or unmodified
* Resources Used: W3Schools, ZyBooks, GeeksforGeeks.
 */

package driver;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Task {
    private final String courseName;
    private final String title;
    private final String description;
    private final LocalDate dueDate;
    private final double estimatedHours;
    private boolean isComplete;

    public Task(String courseName, String title, String description, LocalDate dueDate, double estimatedHours) {
        this.courseName = courseName;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.estimatedHours = estimatedHours;
        this.isComplete = false;
    }

    private Task(String courseName, String title, String description, LocalDate dueDate, double estimatedHours, boolean isComplete) {
        this(courseName, title, description, dueDate, estimatedHours);
        this.isComplete = isComplete;
    }

    public void markComplete() {
        isComplete = true;
    }

    public long daysUntilDue() {
        return ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
    }

    public String toFileString() {
        return String.join("|", encode(courseName), encode(title), encode(description), dueDate.toString(), Double.toString(estimatedHours), Boolean.toString(isComplete));
    }

    public static Task fromFileString(String line) {
        String[] fields = line.split("\\|", -1);

        if (fields.length != 6) {
            throw new IllegalArgumentException("Invalid task record");
        }

        return new Task(decode(fields[0]), decode(fields[1]), decode(fields[2]), LocalDate.parse(fields[3]), Double.parseDouble(fields[4]), Boolean.parseBoolean(fields[5]));
    }

    private static String encode(String value) {
        return value.replace("%", "%25").replace("|", "%7C").replace("\n", "%0A").replace("\r", "%0D");
    }

    private static String decode(String value) {
        return value.replace("%0D", "\r").replace("%0A", "\n").replace("%7C", "|").replace("%25", "%");
    }

    public String getCourseName() {
        return courseName;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public double getEstimatedHours() {
        return estimatedHours;
    }

    public boolean isComplete() {
        return isComplete;
    }

    @Override
    public String toString() {
        long days = daysUntilDue();
        String dueStatus;

        if (days < 0) {
            dueStatus = "Overdue by " + Math.abs(days) + " day(s)";
        } else if (days == 0) {
            dueStatus = "Due today";
        } else {
            dueStatus = "Due in " + days + " day(s)";
        }

        return courseName + " | " + title + " | " + description + " | " + dueStatus + " | " + estimatedHours + " hour(s)" + " | " + (isComplete ? "Complete" : "Incomplete");
    }
}
