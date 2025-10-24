import java.util.*;
class product{
    public static void main(String[] args) {
        int x[][] = new int[3][3];
        int y[][] = new int[3][3];
        int z[][] = new int[3][3];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first matrix");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                x[i][j]=sc.nextInt();
            }
        }

        System.out.println("Enter second matrix");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                y[i][j]=sc.nextInt();
            }
        }


        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                z[i][j]=x[i][j]*y[i][j];
            }
        }

        System.out.print("Result of matrix\n");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(z[i][j]+" ");
            }
            System.out.println();
        }
    }
}