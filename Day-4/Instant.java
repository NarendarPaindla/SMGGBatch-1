import java.time.Duration;
import java.time.Instant;
public class Instant {
    public static void main(String[] args) {
        Instant now=Instant.now();
        System.out.println("Current Instant: "+now);
        Instant specific=Instant.parse("2023-10-05T10:15:30.00Z");
        System.out.println("Specific Instant: "+specific);
        
        System.out.println("Instant after 1 hour: "+later);
        Duration duration=Duration.between(now, later);
        System.out.println("Duration in seconds: "+duration.getSeconds());
    }
}
