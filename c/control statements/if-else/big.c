#include<stdio.h>
int main()
{
    int a, b, c;
    printf("Enter a, b, c");
    scanf("%d%d%d", &a, &b, &c);
    if(a>=b && a>=c){
// printf("A is the biggest number");
printf("%d is the biggest number", a);
    }
    else if(b>=a && b>=c){
// printf("B is the biggest number");
printf("%d is the biggest number", b);
    }

    else{
        // printf("C is the big");
        printf("%d is the largest" , c);
    }

    return 0;
}