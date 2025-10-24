#include<stdio.h>
int main()
{
    int i;
    int j=0;
    printf("*******Satish store*******");
    printf("Name of items           Price \n");
    printf("__________________________ \n");
    printf("1. Ponds              Rs. 35.00 \n");
    printf("2. Lux              Rs. 90.00 \n");
    printf("3. Pears              Rs. 75.00 \n");
    printf("4. Dove              Rs. 55.00 \n");
     printf("__________________________");
     printf("Enter your choice :");
     scanf("%d", &i);
     switch(i)
     {
        case 1:
        printf("\n Enter your quantity");
        scanf("%d", &j);
        printf("\n The cost of %d ponds is = Rs %d", j,j*35);
        break;
        case 2:
        printf("\n Enter your quantity");
        scanf("%d", &j);
        printf("\n The cost of %d lux is = Rs %d", j,j*90);
        break;
        case 3:
        printf("\n Enter your quantity");
        scanf("%d", &j);
        printf("\n the cost of %d pears is Rs = %d", j,j*75);
        break;
        case 4:
        printf("\n Enter your quantity");
        scanf("%d", &j);
        printf("\n the cost of %d pears is Rs = %d", j,j*55);
        break;
        default:
        printf("Invalid input");
     }
     return 0;
}