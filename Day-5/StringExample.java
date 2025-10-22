public class StringExample {
    public static void main(String[] args) {
        try {
            String str = null;
            str.length();
        } catch (NullPointerException e) {
            System.out.println("Error: Attempted to access a method on a null string.");
        }
    }
}
