#include<stdio.h>
int main()
{
    int a = 10, b = 20;
    printf ("the value of a =%d, b = %d before swaping", a,b);
    a = a + b;
    b = a - b;
    a = a - b;
    printf("Value of a =%d, b=%d after swap", a,b);
    return 0;
}