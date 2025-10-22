import java.util.Random;
public class D {
    public static void main(String[] args) {
       Random rand=new Random();
       System.out.println("Random number : "+rand.nextInt(-8));
       System.out.println("Random number : "+rand.nextDouble(1,100));
       System.out.println("Random number : "+rand.nextBoolean());

    }
}
