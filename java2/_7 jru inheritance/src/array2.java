import java.util.*;
class arr{
    public static void main(String[] args) {
        int x[] = new int[5];
        int i;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter five number");
        for(i=0;i<5;i++)
        {
            x[i]=sc.nextInt();
        }

        System.out.println("Accessing all members");
        for(i=0;i<5;i++)
        {
            System.out.println(" "+x[i]);
        }
    }
}