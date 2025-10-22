public class StringCharacterMethodsDemo {
    public static void main(String[] args) {
        String str = "Hello Java"; // Note: contains Unicode emoji

        System.out.println("Original String: " + str);
        System.out.println("--------------------------------------");

        // 1. charAt(int index)
        System.out.println("1️⃣ charAt(int index):");
        System.out.println("Character at index 1: " + str.charAt(1)); // 'e'
        // System.out.println(str.charAt(100)); // Would throw IndexOutOfBoundsException
        System.out.println();

        // 2. toCharArray()
        System.out.println("2️⃣ toCharArray():");
        char[] chars = str.toCharArray();
        System.out.print("Characters: ");
        for (char c : chars) {
            System.out.print(c + " ");
        }
        System.out.println("\n");

        // 3. getChars(int srcBegin, int srcEnd, char[] dst, int dstBegin)
        System.out.println("3️⃣ getChars(int srcBegin, int srcEnd, char[] dst, int dstBegin):");
        char[] dest = new char[10];
        str.getChars(0, 5, dest, 0); // Copies "Hello"
        System.out.println("Copied chars: " + new String(dest)); 
        System.out.println();

        // 4. substring(int beginIndex, int endIndex)
        System.out.println("4️⃣ substring(int beginIndex, int endIndex):");
        String sub = str.substring(6, 8); // Extracts the globe emoji "🌍"
        System.out.println("Substring (6,8): " + sub);
        System.out.println();

        // 5. subSequence(int start, int end)
        System.out.println("5️⃣ subSequence(int start, int end):");
        CharSequence seq = str.subSequence(0, 5);
        System.out.println("Subsequence (0,5): " + seq);
        System.out.println();

       
    }
}
