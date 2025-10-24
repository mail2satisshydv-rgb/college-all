import java.util.*;
class main
{
    public static void main(String[] args)
    {
        int a,b,ch,r;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter two number");
        a=sc.nextInt();
        b=sc.nextInt();
        System.out.println("1 addition");
        System.out.println("2 subtract");
        System.out.println("3 division");
        System.out.println("4 multiplication");
        System.out.println("5 exit");
        System.out.println("enter your choice");
        ch=sc.nextInt();
        switch(ch)
        {
            case 1:
                r=a+b;
                System.out.println("addition="+r);
                break;
            case 2:
                r=a-b;
                System.out.println("subtract="+r);
                break;
            case 3:
                r=a/b;
                System.out.println("divide="+r);
                break;
            case 4:
                r=a*b;
                System.out.println("multiply="+r);
                break;
            case 5:
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}