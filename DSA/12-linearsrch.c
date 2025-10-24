#include<stdio.h>
int main()
{
    int a[10], i, item,n;
    printf("\n Enter number of element of an array: \n");
    scanf("%d", &n);
     for(i=0;i<n;i++){
printf("\n enter elements: \n");
 scanf("%d", & a[i]);
     }
    
    printf("\n Enter item to search: \n");
    scanf("%d", &item);
    for(i=0;i<n;i++)
    {
        if(a[i] == item)
        {
printf("\n item found at location %d", i+1);
break;
        }
    }
    if(i==n)
    {
        printf("\n element not found ");
       
    }
 return 0;
}