public class ThrowBasic {
    public static void check(int age){
        if(age<18){
            throw new ArithmeticException("Underage: "+age);
        }else{
            System.out.println("Eligible to vote: "+age);
        }
    }
    public static void main(String[] args) {
       try {
            check(20);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
