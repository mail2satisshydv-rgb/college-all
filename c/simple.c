#include<stdio.h>
#include<conio.h>


int main()
{
    int principal = 30000;
    float rate = 8;
    int time = 3;
    float simple_interest;
    simple_interest = (principal*rate*time)/1000;
    printf("simple interest is =%f ", simple_interest);
    
    return 0;
}