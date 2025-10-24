import java.util.*;
class student{
    int rollno, sub1, sub2;
    void getdata(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter roll no");
        rollno = sc.nextInt();
        System.out.println("Enter two subject marks");
        sub1 = sc.nextInt();
        sub2 = sc.nextInt();

    }
}
class result extends student{
    int total;
    void calculate(){
        total = sub1+sub2;
    }
    void display(){
        System.out.println("roll no=" +rollno);
        System.out.println("total=" +total);
    }
}
class demo{
    public static void main(String[] args) {
        result obj = new result();
        obj.getdata();
        obj.calculate();
        obj.display();
    }
}