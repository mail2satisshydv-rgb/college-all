import java.util.Scanner;
class trans
{
    public static void main(String[] args) {
        int a[][]=new int[2][2];
        Scanner r=new Scanner(System.in);
        System.out.print("Enter array data:\n");
        for (int i=0;i<=1;i++)//represent rows
        {
            for(int j=0;j<=1;j++)     // represent column
            {
a[i][j] = r.nextInt();
            }
        }

        System.out.print(" Array matrix:\n");
        for (int i=0;i<=1;i++)//represent rows
        {
            for(int j=0;j<=1;j++)// represent column
            {
                System.out.print(a[i][j]+" "); //to get horizontal space
            }
            System.out.print("\n");
        }

        System.out.print("Transpose matrix:\n");
        for (int i=0;i<=1;i++)//represent rows
        {
            for(int j=0;j<=1;j++)// represent column
            {
                System.out.print(a[j][i]+" ");
            }
            System.out.print("\n");
        }
    }
}