#include<stdio.h>
int main()
{
    int n, factorial = 1;
    printf("Enter no to find its factorial");
    scanf("%d", &n);
for(int i=1; i<=n; i++)
{
    factorial = factorial*i;
    
}
printf("factorial =%d", factorial);
}