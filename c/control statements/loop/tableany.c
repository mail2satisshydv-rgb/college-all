#include<stdio.h>
int main()
{
    int b;
    printf("Enter the no to find its table");
    scanf("%d", &b);
    for (int a=1; a<=10; a++)
    {
        printf("%d*%d = %d \n", b,a,b*a);
    }
    return 0;
}