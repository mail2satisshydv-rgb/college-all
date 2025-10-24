#include<stdio.h>
int main()
{
    int a[2][3], b[2][3], c[2][3], i,j;
    printf("enter first matrix:\n");
    //a ke liye
     for(i=0;i<2;i++)
    {
        for(j=0;j<3;j++)
        {
            scanf("%d", &a[i][j]);
        }
    }

// b ke liye
printf("enter second matrix:\n");
     for(i=0;i<2;i++)
    {
        for(j=0;j<3;j++)
        {
            scanf("%d", &b[i][j]);
        }
    }

// a matrix print karane ke liye
    printf("\nThe first matrix is:\n");
    for(i=0;i<2;i++)
    {
        for(j=0;j<3;j++)
        {
            printf("%d\t", b[i][j]);
        }
        printf("\n");
    }

    // b matrix print karane ke liye
    printf("\nThe second matrix is:\n");
    for(i=0;i<2;i++)
    {
        for(j=0;j<3;j++)
        {
            printf("%d\t", b[i][j]);
        }
         printf("\n");
    }

    // c ke liye.
    printf("\n the sum matrix is: \n");
     for(i=0;i<2;i++)
    {
        for(j=0;j<3;j++)
        {
            // scanf("%d", &b[i][j]);
            c[i][j] = a[i][j] + b[i][j];
             printf("%d\t", c[i][j]);
        }
        printf("\n");
    }
    return 0;
}