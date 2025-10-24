#include<stdio.h>
 int a, b;
void swap(int *x, int *y)
{
int temp;
temp = *x;
*x = *y;
*y = temp;
//  printf("value of a = %d and b= %d after swap", *x,*y);

}

int main()
{
   
    a =10;
    b =20;
    printf("Value of a = %d and b = %d before swap \n", a,b);
    swap(&a, &b);
    printf("value of a = %d and b= %d after swap", a,b);
}