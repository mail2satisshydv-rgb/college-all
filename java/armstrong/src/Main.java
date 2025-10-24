import java.util.*;
class armstrong
{
    public static void main(String[] args)
    {
        int n,n1,sum=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter any number:");
        n=sc.nextInt();
        n1=n;
        while(n!=0)
        {
            sum=sum+(n%10)*(n%10)*(n%10);
            n=n%10;
        }
        if(n1==sum)
        {
            System.out.println("armstrong number");
        }
        else
        {
            System.out.println("not armstrong number");
        }
    }
}