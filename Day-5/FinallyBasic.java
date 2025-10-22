public class FinallyBasic {
    public static void main(String[] args) {
        try {
            System.out.println("In try");
            int x = 5 / 0;               // throws
        } catch (ArithmeticException e) {
            System.out.println("In catch: " + e.getMessage());
        } finally {
            System.out.println("In finally (always runs)");
        }
        System.out.println("After finally");
    }
}