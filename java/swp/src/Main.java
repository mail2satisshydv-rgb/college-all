import java.util.*;
class swap
{
    public static void main(String[] args)
    {
        int x,y,t;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two number");
        x = sc.nextInt();
        y = sc.nextInt();
        System.out.println("Number before swapping = "+x +" "+y);
        t = x;
        x = y;
        y = t;
        System.out.println("Number after swapping = "+x +" "+y);
    }
}