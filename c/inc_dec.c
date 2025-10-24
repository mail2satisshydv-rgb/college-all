#include<stdio.h>
int main()
{
    int a=7, b=70;
    float c=8.5, d=82.5;
     printf ("value is first printed then incremented (a++)=%d\n",a++);
    printf ("value is incremented then print (++a)=%d\n",++a);
   
   printf ("value is first printed then decrement (b--)=%d\n",b--);
    printf ("value is decrement then print (--b)=%d\n",--b);
    
    printf ("value is incremented then print (++c)=%f\n",++c);
    printf ("value is decrement then print(--d)=%f\n",--d);
}