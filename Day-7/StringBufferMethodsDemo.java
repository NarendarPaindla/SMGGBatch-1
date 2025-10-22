public class StringBufferMethodsDemo {
    public static void main(String[] args) {
        // Initialize a StringBuffer
        StringBuffer sb = new StringBuffer("Java");
        System.out.println("Original StringBuffer: " + sb);
        System.out.println("------------------------------------");

        // 1️⃣ append() — Adds text at the end
        sb.append(" Programming");
        System.out.println("1️⃣ After append(): " + sb);

        // 2️⃣ insert() — Inserts text at a specific index
        sb.insert(4, " Language");
        System.out.println("2️⃣ After insert(4, \" Language\"): " + sb);

        // 3️⃣ replace() — Replaces a portion of text
        sb.replace(0, 4, "Python");
        System.out.println("3️⃣ After replace(0, 4, \"Python\"): " + sb);

        // 4️⃣ delete() — Deletes a portion of text
        sb.delete(6, 15);
        System.out.println("4️⃣ After delete(6, 15): " + sb);

        // 5️⃣ reverse() — Reverses the sequence
        sb.reverse();
        System.out.println("5️⃣ After reverse(): " + sb);

        // 6️⃣ capacity() — Current buffer capacity
        System.out.println("6️⃣ Current capacity: " + sb.capacity());

        // 7️⃣ length() — Current length of the string
        System.out.println("7️⃣ Current length: " + sb.length());

        // 8️⃣ ensureCapacity(int) — Ensures minimum buffer capacity
        sb.ensureCapacity(50);
        System.out.println("8️⃣ After ensureCapacity(50): capacity = " + sb.capacity());

        // 9️⃣ toString() — Converts to normal immutable String
        String normalString = sb.toString();
        System.out.println("9️⃣ Converted to String: " + normalString);

        System.out.println("\n✅ All StringBuffer methods demonstrated successfully!");
    }
}
