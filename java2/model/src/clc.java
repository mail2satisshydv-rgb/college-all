import java.util.*;
class edition
{
    public static void main(String[] args)
    {
        char operator;
        int a,b,r;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter two number");
        a=sc.nextInt();
        b=sc.nextInt();
        System.out.println("Choose operator");
        System.out.println("+");
        System.out.println("-");
        System.out.println("/");

        operator = sc.next().charAt(0);



        switch(operator)
        {
            case '+':
                r=a+b;
                System.out.println("addition="+r);
                break;
            case '-':
                r=a-b;
                System.out.println("subtract="+r);
                break;
            case '/':
                r=a/b;
                System.out.println("divide="+r);
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}