import java.util.*;
class Employee
{
    int salary,t;
    String n;
    String post;
    void getdata()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee Name:");
        n =sc.nextLine();

        System.out.print("Enter Designation: ");
        post =sc.nextLine();

        System.out.print("Enter Salary: ");
        salary =sc.nextInt();
    }


    void total(){
        t= salary*12;
    }
    void display()
    {

        System.out.println("designation =" +post);
        System.out.println("annual salary =" +t);
        System.out.println("Name =" +n);
    }
}
class Employee1
{
    public static void main(String[] args) {
        Employee obj = new Employee ();
        obj.getdata();

        obj.total();
        obj.display();
    }
}


