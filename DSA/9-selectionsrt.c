#include<stdio.h>
int main()
{
    int a[10] = {2,4,5,7,8};
    int i,j,min,temp;
    
    for(i=0; i<4; i++)
    {
        int min = i;
for(j=i+1; j<5; j++)
{
if (a[j] < a[min])
{
    min = j;
}
}
temp = a[i];
    a[i] = a[j];
    a[j] = temp;
    }
   
    printf("after sorting:");
    for(i = 0; i<5; i++)
    {
        printf("%d ", a[i]);
    }
    return 0;
}