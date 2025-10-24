#include<stdio.h>
int main()
{
    int marks[5], i;
    printf("Enter marks of five subject:");
    for(int i = 0; i<5; i++)
    {
        printf("Enter marks of subject[%d]: " , i);
        scanf("%d", & marks[i]);
    }
    printf("The marks you entered are:");
    for(int i = 0; i<5; i++)
    {
       printf("%d\n", marks[i]);
        
    }
    return 0;
    
}