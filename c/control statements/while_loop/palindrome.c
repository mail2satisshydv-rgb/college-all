#include<stdio.h>
int main()
{
    int n, r, palin, reverse;
    reverse = 0;
    printf("Enter the value");
    scanf("%d", &n);
    palin = n;
    while(n!=0)
    {
// n%10 = r; this way is wrong
r = n%10;
reverse = n*10+r;
n = n/10;
    }
    if(palin = reverse)
    {
        printf("no. is palindrome");
    }
    else{
printf("no. is not palindrome");
    }
    return 0;
}