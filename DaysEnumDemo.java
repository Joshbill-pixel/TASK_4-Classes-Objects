// Enum to represent days of the week
enum Day {
    SUNDAY,
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY
}

// Superclass
class Week {
    // Method to display all days
    public void showDays() {
        System.out.println("Days of the week:");
        for (Day day : Day.values()) {
            System.out.println(day);
        }
    }
}

// Subclass
class DisplayWeek extends Week {
    // Subclass can extend or customize functionality
    public void displayMessage() {
        System.out.println("Below are the days of the week using enum:");
    }
}

// Main class
public class DaysEnumDemo {
    public static void main(String[] args) {
        DisplayWeek dw = new DisplayWeek();
        dw.displayMessage(); // Subclass method
        dw.showDays();       // Superclass method
    }
}
