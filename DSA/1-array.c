#include<stdio.h>
int main()
{
    int a[10], size, i;
    // a[10] means we can input 10 values in our array
    printf("Enter size of an array:");
    scanf("%d", & size);
    for(i=0; i<size; i++)
    {
        printf("Enter element of a [%d]:" ,i);
        scanf("%d", & a[i]);
    }

    for(i=0; i<size; i++)
    {
        printf("a[%d] = %d:" ,i, a[i]);
       
    }
return 0;
}