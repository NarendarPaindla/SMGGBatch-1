import java.util.Random;
public class D {
    public static void main(String[] args) {
       Random r=new Random();
       System.out.println(r.nextInt(1,6));
        System.out.println("double in [0,1): " + r.nextDouble());
        System.out.println("boolean:         " + r.nextBoolean());
    }
}
