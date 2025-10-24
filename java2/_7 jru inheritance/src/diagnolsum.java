import java.util.*;
class diagnol{
    public static void main(String[] args) {
        int x[][]= new int[3][3];


        Scanner sc=new Scanner(System.in);
        System.out.println("Enter first matrix");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                x[i][j]=sc.nextInt();
            }
        }
        int sum=0;
        for(int i=0;i<3;i++){
            {
                for(int j=0;j<3;j++)
                {
               if(i==j) {
                   sum = sum + x[i][j];
               }
                }
            }

        }
        System.out.print(sum);
    }
}