import java.util.*;
class Palind
{
    public static void main(String[] args)
    {
        int n, r, palin, reverse;
        reverse = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number");
        n = sc.nextInt();
        palin = n;
        while(n!=0)

        {
            r = n%10;
            reverse = (reverse*10)+r;
            n = n/10;
        }
        if(palin == reverse)
        {
            System.out.println("it is palindrome");
        }
        else{
            System.out.println("it is not palindrome");
        }

    }
}