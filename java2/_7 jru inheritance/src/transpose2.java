import java.util.*;
class trans2{
    public static void main(String[] args) {
        int x[][] = new int[3][3];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array data:\n");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                x[i][j]=sc.nextInt();
            }
        }

        System.out.print("Array matrix:\n");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(x[i][j]+" ");
            }
            System.out.println();
        }

        System.out.print("transpose matrix:\n");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(x[j][i]+" ");
            }
            System.out.println();
        }

    }
}