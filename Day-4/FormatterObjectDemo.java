// FormatterObjectDemo.java
import java.util.Formatter;

public class FormatterObjectDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        Formatter fmt = new Formatter(sb);

        fmt.format("Hello %s, your balance is ₹%,.2f%n", "Asha", 50234.75);
        fmt.format("Binary of %d is %s", 25, Integer.toBinaryString(25));

        System.out.println(sb.toString());

        fmt.close(); // Always close when done
    }
}
