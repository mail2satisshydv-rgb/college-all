import java.util.*;
class Average
{
    int s1,s2,s3,a;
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
    void display()
    {

        System.out.println("Average =" +a);
    }
}
class Average1
{
    public static void main(String[] args) {
        Average obj = new Average ();
        obj.getdata();
        obj.calculate();
        obj.display();
    }
}