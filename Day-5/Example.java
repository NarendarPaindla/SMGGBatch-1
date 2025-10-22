import java.util.Scanner;

public class Example {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       System.out.print("Enter a value:");
       int a=sc.nextInt();
        System.out.print("Enter b value:");
       int b=sc.nextInt();
        try{
            System.out.println("Result :"+(a/b));
        }catch(ArithmeticException e){
            System.out.println("Error: Division by zero is not allowed.");
    }        
    }
}