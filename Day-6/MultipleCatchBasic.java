public class MultipleCatchBasic {
    public static void main(String[] args) {
        try {
            int[] numbers = {10, 20, 30};
            int result = numbers[3] / 0;  // Two potential exceptions
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index issue: " + e);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic issue: " + e);
        }
        System.out.println("Program completed");
    }
}