//multidimensional array ie matrix
import java.util.*;
class matrix{
    public static void main(String[] args) {
        int x[][] = new int[3][3];
        int i,j;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of matrix in 3*3");
        for(i=0;i<3;i++){
            for(j=0;j<3;j++){
                x[i][j] = sc.nextInt();
            }
        }
       System.out.println("Displaying value of matrix");
        for(i=0;i<3;i++)
        {
            for(j=0;j<3;j++)
            {
                System.out.println(x[i][j]);
            }
            System.out.println();
        }

    }
}