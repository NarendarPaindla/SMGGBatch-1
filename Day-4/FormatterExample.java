public class FormatterExample {
    public static void main(String[] args) {
        String name="John";
        int age=30;
        double height=5.956;
        System.out.println("Name: "+name+", Age: "+age+", Height: "+height);
        System.out.printf("Name: %s, Age: %d, Height: %.2f\n",name,age,height);
        System.out.printf("Name: %s, Age: %-5d, Height: %.2f\n",name,age,height);
        System.out.printf("Name: %s, Age: %08d, Height: %.2f\n",name,age,height);
    }

}