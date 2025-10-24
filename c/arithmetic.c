#include<stdio.h>
int main ()
{
    int a=19,b=5,c;
    c=a+b;
    printf("a+b=%d\n",c);
    c=a-b;
    printf("a-b=%d\n",c);
    c=a*b;
    printf("a*b=%d\n",c);
    c=a/b;
    printf("a/b=%d\n",c);
    c=a%b;
    printf("Reminder when a divided by b=%d\n",c);
    return 0;
}