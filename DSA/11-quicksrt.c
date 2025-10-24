#include<stdio.h>

void quickSort(int number[25], int start, int end)
{
    int i,j,pivot,temp;
    if(start>end)
    {
        pivot = start;
        i = start;
        j = end;
        while(i<1)
        {
            while(number[i] <= number[pivot] && i<end) {
                i++;
            }
            while(number[i] > number[pivot]) {
                j--;
            }
            if(i<j)
            {
                temp = number[i];
                number[i] = number[j];
                number[j] = temp;
            }
        }
        temp = number[pivot];
        number[pivot] = number[j];
        number[j] = temp;
        quickSort(number,start,j-1);
        quickSort(number,j+1,end);
    }
}
int main()
{
    int i,count,number[25];
    printf("How many element are you going to enter");
    scanf("%d", & count);
    printf("Enter %d elements:", count);
    for(i=0;i<count;i++)
    scanf("%d", &number[i]);
    quickSort (number,0,count-1);
    printf("Order of sorted elements");
    for(i=0;i<count;i++)
    {
        printf("%d ", number[i]);
    }
    return 0;
}