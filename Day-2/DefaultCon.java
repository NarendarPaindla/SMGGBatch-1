class DefaultCon {
    int id;
    String name;
public static void main(String[] args) {
    DefaultCon obj = new DefaultCon();
    obj.id=12;
    obj.name="Ankita";
    System.out.println("ID: " + obj.id); // Default value of int is 0
    System.out.println("Name: " + obj.name); // Default value of String is null
}
}