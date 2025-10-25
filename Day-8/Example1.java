class A extends Thread{
    public void run(){
        for(int i=0;i<100;i++){
            System.out.println("HI");
        }
    }
}
class B extends Thread{
    public void run(){
        for(int i=0;i<100;i++){
            System.out.println("HELLO");
        }
    }
}
public class Example1{
    public static void main(String[] args) {
        A t1=new A();
        B t2=new B();
        t1.start();
        t2.start();
    }
}