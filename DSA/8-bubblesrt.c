#include<stdio.h>
int main()
{
    int a[10] = {5,3,2,1,4};
    int i,j,temp;
    for(i=0;i<4;i++)
    {
        for(j=0;j<4;j++)    
        {
            if(a[j] > a[j+1])
            {
                temp = a[j+1];
                a[j+1] = a[j];
                a[j] = temp;
            }
        }
    }
    printf("after sorting: ");
    for(i=0; i<4; i++)
    {
        printf("%d ", a[i]);
    }
    return 0;
}