enum Types
{
    EMPLOYEE,
    MANAGER,
    ADMIN
}
public class Roles{
    public static void main(String[] args) {
        Types role = Types.EMPLOYEE;
        System.out.println("The selected role is: " + role);
    }
}