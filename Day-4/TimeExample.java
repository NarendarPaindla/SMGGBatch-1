import java.time.LocalDate;
import java.time.LocalTime;
public class TimeExample {
  public static void main(String[] args) {
    LocalDate today = LocalDate.now();
    System.out.println("Today's date: " + today);
    LocalTime time = LocalTime.now();
    System.out.println("Current time: " + time);
     LocalDate tod = LocalDate.of(2024, 6, 20);
    System.out.println("Specific date: " + tod);
  }  
}
