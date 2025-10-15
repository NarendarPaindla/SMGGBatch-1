class NoArgConstructorExample {
    int number;
    String name;

    // No-argument constructor
    public NoArgConstructorExample() {
        this.number = 0;
        this.name = "Default Name";
    }

    public void display() {
        System.out.println("Number: " + number + ", Name: " + name);
    }
}