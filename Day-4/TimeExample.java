import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class TimeExample {
  public static void main(String[] args) {
    LocalDate today =LocalDate.now();
    System.out.println("Today's Date: "+today);
    LocalTime time=LocalTime.now();
    System.out.println("Current Time: "+time);
    LocalDateTime dateTime=LocalDateTime.now();
    System.out.println("Current Date and Time: "+dateTime);
    System.out.println("Month Date: "+today.getMonth());
    System.out.println("Month Date: "+today.getDayOfMonth());
  }  
}
