import java.util.Vector;

public class ArrayVsVectorExample {
    public static void main(String[] args) {
        // 1️⃣ Arrays - Fixed Size
        int[] array = new int[3];    // size fixed to 3
        array[0] = 10;
        array[1] = 20;
        array[2] = 30;

        System.out.println("=== Array Example ===");
        System.out.print("Array Elements: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        // ❌ Can't add more elements than declared size
        // array[3] = 40; // This will cause ArrayIndexOutOfBoundsException

        // 2️⃣ Vectors - Dynamic Size
        Vector<Integer> vector = new Vector<Integer>();
        vector.add(10);
        vector.add(20);
        vector.add(30);
        vector.add(40);   // ✅ You can add more elements dynamically

        System.out.println("\n\n=== Vector Example ===");
        System.out.println("Vector Elements: " + vector);
        System.out.println("Vector Size: " + vector.size());

        // Adding more elements dynamically
        vector.add(50);
        System.out.println("After Adding One More Element: " + vector);
        System.out.println("Updated Vector Size: " + vector.size());

        // Accessing elements similar to arrays
        System.out.println("\nAccess element at index 2 in Vector: " + vector.get(2));
    }
}
