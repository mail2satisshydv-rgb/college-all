import java.util.*;
class bubble{
    public static void main(String[] args) {
        int x[] = new int[5];
        int i,j,t;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter five numbers");
        for(i=0; i<5;i++)
        {
            x[i]=sc.nextInt();
        }
        for(i=0;i<4;i++)
        {
            for(j=0;j<4-i;j++)
            {
                if(x[j]>x[j+1])
                {
                    t=x[j];
                    x[j]=x[j+1];
                    x[j+1]=t;
                }
            }
        }
        System.out.println("Number in sorted order");
        for(i=0;i<5;i++)
        {
            System.out.println(" "+x[i]);
        }
    }
}