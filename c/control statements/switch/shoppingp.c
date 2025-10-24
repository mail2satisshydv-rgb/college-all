#include<stdio.h>
int main()
{
    int i;
    int j = 0;
    printf("**************Satish store************* \n");
    printf("Name of items            Price \n");
    printf("---------------------------------------------\n");
    printf("1. Galaxy s21 fe               Rs.32000");
    printf("2. Galaxy buds pro               Rs.7200");
    printf("3. Galaxy tab s6 lite               Rs.22000");
    printf("4. Galaxy Z flip               Rs.150000");
    printf("5. S pen               Rs.150000");
    printf("6. galaxy s24 ultra              Rs.150000");
    printf("7. Galaxy buds pro               Rs.150000");
    printf("8. Vaccum cleaner               Rs.150000");
    printf("9. refrigarator               Rs.150000");
    printf("10. bootle               Rs.150000");
    printf("Enter Your choice");
    scanf("%d", &i);
    switch(i){
        case 1: 
        printf("Enter your quantity");
        scanf("%d", &j);
        printf("The cost of %d s21 is = %d", j, j*32);
        break;
        case 2: 
        printf("Enter your quantity");
        scanf("%d", &j);
        printf("The cost of %d buds pro is = RS.%d", j, j*72);
        break;
        case 3: 
        printf("Enter your quantity");
        scanf("%d", &j);
        printf("The cost of %d tab s6 is = %d", j, j*22);
        break;
        case 4: 
        printf("Enter your quantity");
        scanf("%d", &j);
        printf("The cost of %d s21 is = %d", j, j*15);
        break;
        case 5: 
        printf("Enter your quantity");
        scanf("%d", &j);
        printf("The cost of %d s21 is = %d", j, j*45);
        break;
        case 6: 
        printf("Enter your quantity");
        scanf("%d", &j);
        printf("The cost of %d s21 is = %d", j, j*72);
        break;
    }

}