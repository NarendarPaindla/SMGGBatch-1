// Superclass
class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Subclass 1
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Subclass 2
class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class DynamicMethodDispatchDemo {
    public static void main(String[] args) {
        Animal a;  // Superclass reference variable

        a = new Dog();   // Reference to Dog object
        a.sound();       // Calls Dog's version of sound()

        a = new Cat();   // Reference to Cat object
        a.sound();       // Calls Cat's version of sound()

        a = new Animal();  // Reference to Animal object
        a.sound();         // Calls Animal's version of sound()
    }
}
