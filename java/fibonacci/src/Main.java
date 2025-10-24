import java.util.Scanner;

class fibo
{
    public static void main(String args[])
    {
        int n,a,b,c,i;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter number of term:");
        n=sc.nextInt();
        a=0;
        b=1;
        System.out.println(a+"  "+b);
        for(i=3;i<=n;i++)
        {
            c=a+b;
            System.out.println(c);
            a=b;
            b=c;
        }
    }
}