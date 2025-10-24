#include<stdio.h>
int main()
{
    int phy, chem, bio, math, comp;
    float per;
    printf("Enter marks of Phy, Chem, bio, math, comp");
    scanf("%d%d%d%d%d", &phy, &chem, &bio, &math, &comp);
    per = (phy+chem+bio+math+comp)/5.0;
    printf("Your percentage is = %.2f\n", per );
    if(per>= 90)
    {
        printf("Your grade is A");
    }
   else if(per<= 80)
   {
        printf("Your grade is B");
    }
   else if(per<= 70)
   {
        printf("Your grade is C");
    }
   else if(per<= 60)
   {
        printf("Your grade is D");
    }
   else if(per<= 40)
   {
        printf("Your grade is E");
    }
    else{
        printf("error");
    }
return 0;
}