public class Student {
    int id;
    String name;
    public Student(int id,String name){
        this.id=id;
        this.name=name;
    }
    public void display(){
        System.out.println("ID: "+id+", Name: "+name);
    }

    public static void main(String[] args) {
        Student s1=new Student(101,"Ankita");
        Student s2=new Student(102,"Riya");
        s1.display();
    }

}
