import java.util.*;
class siUnit
{
    public static void main(String[]args)
    {
        int p,r,t;
        float si;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter principal amount:");
        p=sc.nextInt();
        System.out.println("Enter rate:");
        r=sc.nextInt();
        System.out.println("Enter time:");
        t=sc.nextInt();
        si=(p*r*t)/100;
        System.out.println("simple interest="+si);
    }
}
