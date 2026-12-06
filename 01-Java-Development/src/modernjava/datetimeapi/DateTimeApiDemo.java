package modernjava.datetimeapi;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class DateTimeApiDemo {
    public static void main(String[] args) {

        //1. Basic Date, Time and DateTime

        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        LocalDateTime currentDateTime = LocalDateTime.now();

        System.out.println("Date: " + today);
        System.out.println("Time: " + now);
        System.out.println("DateTime: " + currentDateTime);


        // 2. Immutability & Adding/Subtracting Dates
        // 'today' remains unchanged; a new object 'nextWeek' is created

        LocalDate nextWeek = today.plusWeeks(1);
        LocalDate pastMonth = today.minusMonths(1);
        System.out.println("\nOriginal Date (Unchanged): " + today);
        System.out.println("Next Week: " + nextWeek);

        // 3. Comparing Dates
        System.out.println("\nIs today before nextWeek? " + today.isBefore(nextWeek));
        System.out.println("Is today after pastMonth? " + today.isAfter(pastMonth));

        // 4. Period (Date-based difference) & Duration (Time-based difference)
        LocalDate projectStart = LocalDate.of(2025, 1, 1);
        Period projectAge = Period.between(projectStart, today);
        System.out.println("\nProject Age: " + projectAge.getYears() + " years, "
                + projectAge.getMonths() + " months, "
                + projectAge.getDays() + " days");

        LocalTime shiftStart = LocalTime.of(9, 0);
        LocalTime shiftEnd = LocalTime.of(17, 30);
        Duration shiftLength = Duration.between(shiftStart, shiftEnd);
        System.out.println("Shift Duration in hours: " + shiftLength.toHours());

        // 5. Formatting & Parsing Date Strings
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm");

        // Formatting (Object -> String)
        String formattedDate = currentDateTime.format(formatter);
        System.out.println("\nFormatted String: " + formattedDate);

        // Parsing (String -> Object)
        String inputDateStr = "25-Dec-2026 10:30";
        LocalDateTime parsedDateTime = LocalDateTime.parse(inputDateStr, formatter);
        System.out.println("Parsed Object: " + parsedDateTime);

        // 6. Timezone Identification & Conversion (ZoneId & ZonedDateTime)
        ZoneId indiaZone = ZoneId.of("Asia/Kolkata");
        ZoneId newYorkZone = ZoneId.of("America/New_York");

        ZonedDateTime indiaTime = ZonedDateTime.now(indiaZone);
        // Convert the exact same instant to New York time
        ZonedDateTime newYorkTime = indiaTime.withZoneSameInstant(newYorkZone);

        System.out.println("\nIndia Time: " + indiaTime.format(formatter));
        System.out.println("New York Time: " + newYorkTime.format(formatter));

        // 7. Instant (Machine Timestamp in UTC)
        Instant timestamp = Instant.now();
        System.out.println("\nUTC Timestamp (Instant): " + timestamp);

    }
}
