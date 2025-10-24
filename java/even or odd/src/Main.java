import java.util.*;
class check
{
    public static void main(String[] args)
    {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number");
        n = sc.nextInt();
        if(n%2 == 0)
        {
            System.out.println("Entered no is even" +n);
        }
        else {
            System.out.println("entered no is odd" +n);
        }
    }
}