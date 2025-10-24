import java.util.*;
class linear{
    public static void main(String[] args) {
        int x[] = new int[10];
int i,search;
Scanner sc = new Scanner(System.in);
System.out.println("Enter elements");
        for(i=0;i<5;i++)
        {
            x[i]=sc.nextInt();
        }
        System.out.println("Enter element to be search");
        search = sc.nextInt();
        for(i=0;i<5;i++)
        {
            if(x[i] == search)
            {
                System.out.println("item found at location" +(i+1));
                break;
            }
        }
        if(i==5)
        {
            System.out.println("Element not found");
        }

    }
}