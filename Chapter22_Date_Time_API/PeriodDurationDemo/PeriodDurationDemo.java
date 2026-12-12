import java.time.*;
import java.time.temporal.ChronoUnit;

public class PeriodDurationDemo {
    public static void main(String[] args) {
        LocalDate birth = LocalDate.of(2001, 6, 20);
        LocalDate today = LocalDate.of(2025, 1, 10);

        Period age = Period.between(birth, today);
        System.out.println("Age: " + age.getYears() + " years "
            + age.getMonths() + " months "
            + age.getDays() + " days");

        long days = ChronoUnit.DAYS.between(birth, today);
        System.out.println("Days lived: " + days);

        LocalTime in  = LocalTime.of(9, 15);
        LocalTime out = LocalTime.of(17, 45);
        Duration worked = Duration.between(in, out);
        System.out.println("Worked: " + worked.toHours() + " h "
            + (worked.toMinutes() % 60) + " min");
    }
}
