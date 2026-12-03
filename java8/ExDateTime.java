import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class ExDateTime {

    public static void main(String[] args) {
        //LocalDate - represents a date without time
        LocalDate date = LocalDate.now();
        System.out.println("Current date: " + date);
        System.out.println("Current date in format dd/MM/yyyy: " + date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("Current date in format E, MMM dd yyyy: " + date.format(DateTimeFormatter.ofPattern("E, MMM dd yyyy")));

        //LocalTime - represents a time without date
        LocalTime time = LocalTime.now();
        System.out.println("Current time: " + time);
        System.out.println("Current time in format HH:mm:ss: " + time.format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        System.out.println("Current time in format hh:mm a: " + time.format(DateTimeFormatter.ofPattern("hh:mm a")));

        //LocalDateTime - represents a date and time
        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println("Current date and time: " + dateTime);
        System.out.println("Current date and time in format dd/MM/yyyy HH:mm:ss: " + dateTime.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        System.out.println("Current date and time in format E, MMM dd yyyy hh:mm a: " + dateTime.format(DateTimeFormatter.ofPattern("E, MMM dd yyyy hh:mm a")));

        //zoned date and time - represents a date and time with a time zone
        ZonedDateTime zonedDateTime = ZonedDateTime.now(ZoneId.of("America/New_York"));
        System.out.println("America/New_York zone date and time: " + zonedDateTime.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));

        //Period represents a date-based amount of time such as '2 years, 3 months and 4 days'.
        Period period = Period.between(LocalDate.of(2020, 1, 1), LocalDate.of(2022, 3, 4));
        System.out.println("Period: " + period.getYears() + " years, " + period.getMonths() + " months, " + period.getDays() + " days");

        //Duration represents a time-based amount of time such as '2 hours, 30 minutes and 45 seconds'.
        Duration duration = Duration.between(LocalTime.of(10, 30, 10), LocalTime.of(12, 45, 20));
        System.out.println("Duration: " + duration.toHours() + " hours, " + duration.toMinutes() % 60 + " minutes, " + duration.getSeconds() % 60 + " seconds");
    }
}

/*
output:
Current date: 2026-12-03
Current date in format dd/MM/yyyy: 03/12/2026
Current date in format E, MMM dd yyyy: Thu, Dec 03 2026
Current time: 18:29:59.626596900
Current time in format HH:mm:ss: 18:29:59
Current time in format hh:mm a: 06:29 pm
Current date and time: 2026-12-03T18:29:59.629599300
Current date and time in format dd/MM/yyyy HH:mm:ss: 03/12/2026 18:29:59
Current date and time in format E, MMM dd yyyy hh:mm a: Thu, Dec 03 2026 06:29 pm
America/New_York zone date and time: 03/12/2026 07:59:59
Period: 2 years, 2 months, 3 days
Duration: 2 hours, 15 minutes, 10 seconds
 */