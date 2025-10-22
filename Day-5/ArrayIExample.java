public class ArrayIExample {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};
        try{
            System.out.println("Accessing array elements:" + numbers[8]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Error: Array index is out of bounds.");
        }
        
    }
}
