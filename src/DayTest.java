import java.util.Scanner;

public class DayTest {
    public static void main(String[] args) {
        System.out.println("Enter a day during the week or weekend:");
        Scanner scanner = new Scanner(System.in);
        String str = scanner.nextLine().toUpperCase();

        Day day = null;
        Day friday = day.FRIDAY;
        System.out.println(friday);
        for (Day days : Day.values()) {
            if (str.equals(days.toString())) {
                day = days;
                break;
            }
        }

        if (day != null) {
            switch (day) {
                case SUNDAY:
                    System.out.println(Day.SUNDAY);
                    break;
                case MONDAY:
                    System.out.println(Day.MONDAY);
                    break;
                case TUESDAY:
                    System.out.println(Day.TUESDAY);
                    break;
                case WEDNESDAY:
                    System.out.println(Day.WEDNESDAY);
                    break;
                case THURSDAY:
                    System.out.println(Day.THURSDAY);
                    break;
                case FRIDAY:
                    System.out.println(Day.FRIDAY);
                    break;
                case SATURDAY:
                    System.out.println(Day.SATURDAY);
                    break;
                default:
                    break;
            }
        }
    }
}
