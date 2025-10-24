#include<stdio.h>
int main()
{
    int key, i, pos = -1, size = 5;
    int arr[5] = {1,20,5,18,30};
    printf("array before deletion:");
    for(i=0; i<size; i++)
    {
        printf("%d", arr[i]);
        printf("\n");
    }
    printf("Enter element to delete:");
    scanf("%d", &key);
    for(i = 0; i<size; i++)
    {
        if (arr[i] == key);
    {
        pos = i;
        break;
    }
}
if(pos!= -1)
{
    for(i=pos; i<size-1; i++)
    {
printf("%d", arr[i]);
    }
}
else{
    printf("element not found \n");
}
return 0;
}