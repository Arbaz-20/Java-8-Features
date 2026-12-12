import java.time.*;
import java.time.format.DateTimeFormatter;

public class DateTimeDemo {
    public static void main(String[] args) {
        // In real code you would often use LocalDate.now()
        LocalDate exam = LocalDate.of(2025, Month.MARCH, 15);
        System.out.println("Exam date   : " + exam);
        System.out.println("Day of week : " + exam.getDayOfWeek());
        System.out.println("Leap year?  : " + exam.isLeapYear());
        System.out.println("Result date : " + exam.plusDays(30));

        LocalTime start = LocalTime.of(9, 30);
        System.out.println("Starts at   : " + start);
        System.out.println("Ends at     : " + start.plusHours(3));

        LocalDateTime slot = LocalDateTime.of(exam, start);
        DateTimeFormatter fmt =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("Formatted   : " + slot.format(fmt));

        LocalDate parsed = LocalDate.parse("2024-08-15");
        System.out.println("Parsed      : " + parsed);
        System.out.println("Before exam?: " + parsed.isBefore(exam));
    }
}
