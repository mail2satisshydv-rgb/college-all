#include<stdio.h>
int main()
{
    int cp;
    printf("enter cost price:");
    scanf("%d",&cp);
     int sp;
    printf("enter selling price:");
    scanf("%d",&sp);
    if(cp<sp){
    printf("its your profit");
    }
    else{
        printf("its your loss");
    }
    return 0;
}