import java.time.*;
import java.time.format.DateTimeFormatter;

public class FormattingParsing {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();

        // Format using a custom pattern
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MMM-yyyy hh:mm a");
        String formatted = now.format(fmt);
        System.out.println("Formatted DateTime: " + formatted);

        // Parse a date string into LocalDate
        String input = "2025-10-20";
        LocalDate parsed = LocalDate.parse(input); // ISO format by default
        System.out.println("Parsed Date: " + parsed);
    }
}
