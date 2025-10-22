public class StringBuilderDemo {
    public static void main(String[] args) {
        // Create a StringBuilder object
        StringBuilder sb = new StringBuilder("Java");
        System.out.println("Initial StringBuilder: " + sb);
        System.out.println("Initial Capacity: " + sb.capacity()); // Default 16 + 4 = 20
        System.out.println("Initial Length: " + sb.length());

        // 1️⃣ append() - add text at the end
        sb.append(" Programming");
        System.out.println("\nAfter append(): " + sb);

        // 2️⃣ insert() - insert text at specific position
        sb.insert(4, " Language");
        System.out.println("After insert(): " + sb);

        // 3️⃣ replace() - replace a portion of text
        sb.replace(0, 4, "Kotlin");
        System.out.println("After replace(): " + sb);

        // 4️⃣ delete() - remove a part of text
        sb.delete(6, 15); // delete from index 6 to 14
        System.out.println("After delete(): " + sb);

        // 5️⃣ reverse() - reverse the entire string
        sb.reverse();
        System.out.println("After reverse(): " + sb);

        // 6️⃣ capacity() - shows current buffer capacity
        System.out.println("\nCurrent Capacity: " + sb.capacity());

        // 7️⃣ ensureCapacity() - increase capacity manually
        sb.ensureCapacity(50);
        System.out.println("After ensureCapacity(50): " + sb.capacity());

        // 8️⃣ length() - number of characters present
        System.out.println("Current Length: " + sb.length());

        // 9️⃣ toString() - convert StringBuilder to String
        String str = sb.toString();
        System.out.println("\nConverted to String: " + str);

        // ✅ Confirming mutability
        sb.append(" Added More Text");
        System.out.println("After modifying again: " + sb);
        System.out.println("Original string (str) remains same: " + str);
    }
}