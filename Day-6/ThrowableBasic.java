public class ThrowableBasic {
    public static void main(String[] args) {
        try {
            int a = 10 / 0;  // ArithmeticException
        } catch (Throwable t) { // can catch both Exception and Error
            System.out.println("Message: " + t.getMessage());
            System.out.println("ToString: " + t.toString());
        }
    }
}