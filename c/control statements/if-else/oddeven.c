#include<stdio.h>
int main()
{
    int a;
    printf("Enter a number = ");
    scanf("%d", & a);
    if (a%2==0)
    {
        printf("Entered number is even");
    }
    else{
        printf("entered no is odd");
    }
    return 0;
}