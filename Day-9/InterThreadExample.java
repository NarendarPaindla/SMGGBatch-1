class Shared {
    boolean ready = false;

    synchronized void produce() {
        System.out.println("Producing...");
        ready = true;
        notify();  // notify consumer
    }

    synchronized void consume() {
        while (!ready) {
            try {
                 wait(); 
            } 
            catch (InterruptedException e) {
                System.out.println("Error");
            }
            try{
            Thread.sleep(10000);
            }catch(InterruptedException e){
                System.out.println("Sleep interrupted");
            }
        }
        System.out.println("Consuming...");
    }
}

public class InterThreadExample {
    public static void main(String[] args) {
        Shared s = new Shared();
        new Thread(() -> s.consume()).start();
        new Thread(() -> s.produce()).start();
    }
}