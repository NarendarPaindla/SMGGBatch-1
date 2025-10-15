class CopyConstructorExample {
    int number;
    String name;

    // Parameterized constructor
    public CopyConstructorExample(int number, String name) {
        this.number = number;
        this.name = name;
    }

    // Copy constructor
    public CopyConstructorExample(CopyConstructorExample obj) {
        this.number = obj.number;
        this.name = obj.name;
    }

    public void display() {
        System.out.println("Number: " + number + ", Name: " + name);
    }
}

public class Main {
    public static void main(String[] args) {
        CopyConstructorExample obj1 = new CopyConstructorExample(10, "Bob");
        CopyConstructorExample obj2 = new CopyConstructorExample(obj1);
        obj2.display();
    }
}