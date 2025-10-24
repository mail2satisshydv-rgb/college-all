//class Demo
//{
//    int a = 10; String b="ankush";
//    void Show()
//    {
//        System.out.print(a + " " +b);
//    }
//}
//class Test
//{
//    public static void main(String[] args) {
//        Demo r = new Demo();
//        r.Show();
//    }
//}




import java.util.*;
class Student
{
    int s1,s2,s3,a,t;
    String b="ankush";
    void getdata()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three subject marks");
        s1 =sc.nextInt();
        s2 =sc.nextInt();
        s3 =sc.nextInt();
    }
    void calculate(){

        a = (s1+s2+s3)/3;
    }

    void total(){
        t=s1+s2+s3;
    }
    void display()
    {

        System.out.println("Average =" +a);
        System.out.println("Total =" +t);
        System.out.println("Name =" +b);
    }
}
class Student1
{
    public static void main(String[] args) {
        Student obj = new Student ();
        obj.getdata();
        obj.calculate();
        obj.display();
        obj.total();
    }
}