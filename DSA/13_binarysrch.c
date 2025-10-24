#include<stdio.h>
int main()
{
    int i,low,high,mid,n,key,array[100];
    printf("enter number of elements: \n");
    scanf("%d", &n);
    for(i=0;i<n;i++){
printf("\n enter elements: \n");
 scanf("%d", & array[i]);
     }

     printf("Enter item to search");
     scanf("%d", &key);

     low = 0;
     high = n-1;
    
     
     while(low<=high){
 mid=(low+high)/2;
if(array[mid]==key){
    printf("element found at %d: \n", mid+1);
    break;
}

else if(key < array[mid])
high = mid-1;
else
low = mid+1;
     }
     return-1;
    //  if(low>high)
    //  {
    //     printf("not found %d isnt present in list: \n", key);
    //  }
     return 0;
}