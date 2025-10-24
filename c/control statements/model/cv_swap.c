#include<stdio.h>
void swap(int x, int y)
{
    int temp;
    temp = x;
    x = y;
    y = temp;
    printf("after swap value of a and b are %d and %d \n" , x,y);
}

int main()
{
    int a, b;
    printf("Enter the value of a");
    scanf("%d", &a);
    printf("Enter the value of b");
    scanf("%d", &b);
    printf("value of a = %d and b = %d before swap \n", a,b);
    swap(a, b);
    return 0;
}