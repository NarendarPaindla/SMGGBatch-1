import java.io.*;

public class IOExceptionExample {
    public static void main(String[] args) {
        try {
            FileReader file = new FileReader("examples.txt"); // Throws IOException
        } catch (IOException e) {
            System.out.println("IOException caught: " + e.getMessage());
        }
    }
}