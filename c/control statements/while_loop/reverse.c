#include<stdio.h>
int main()
{
    int n,r,reverse;
    reverse = 0;
    printf("Enter the value");
    scanf("%d", &n);
    while(n!=0)
    {
        r = n%10;
        reverse = reverse*10+r;
        n = n/10; //if no. is pallindrome final value of n will become 0 eventually.
        //and while condition will be false.

    }
     printf("%d", reverse);
   
}