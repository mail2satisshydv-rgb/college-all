#include<stdio.h>
int main()
{
    int phy, chem, math, bio, comp;
    float per;
    printf("Enter marks of phy, chem, math, bio, comp");
    scanf("%d%d%d%d%d", &phy, &chem, &math, &bio, &comp);
per=(phy+chem+math+bio+comp)/5.0;
printf("your percentage is= %.2f\n", per );
if(per>= 90){
printf("Your grade is A");
}
if(per>= 80){
printf("Your grade is B");
}
if(per>= 70){
printf("Your grade is C");
}
if(per>= 60){
printf("Your grade is D");
}
if(per= 40){
printf("Your grade is E");
}
else
{
    printf("Erroreeee");
}
return 0;
}