public class AutoBoxingUnboxing {
    public static void main(String[] args) {
        int num = 100;

        // Autoboxing: primitive -> wrapper
        Integer obj = num;
        System.out.println("Autoboxing: " + obj);

        // Unboxing: wrapper -> primitive
        int num2 = obj;
        System.out.println("Unboxing: " + num2);
    }
}