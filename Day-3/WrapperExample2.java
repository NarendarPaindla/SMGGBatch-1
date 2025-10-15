import java.util.ArrayList;

public class WrapperExample2 {
    public static void main(String[] args) {
        Integer x = Integer.valueOf(10);  // wrapping primitive int into Integer object
        System.out.println("x: " + x);
        ArrayList<Integer> list = new ArrayList<>();
        list.add(x);             // ✅ works because Integer is an object
        list.add(20);            // Autoboxing happens (primitive -> object)

        System.out.println("ArrayList: " + list);
    }
}

// int a = 5;
// Integer b = a;  // autoboxing

// Integer c = 10;
// int d = c;  // unboxing