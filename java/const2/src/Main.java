class Avg{
int s1,s2,s3;
Avg(int s1,int s2,int s3){
   x=s1;
   y=s2;
   z=s3;
}
void average()
{
    q=(s1+s2+s3)/3;
}
void display()
{
    System.out.println("Average =" +q );
}
}
class Avg1{
    public static void main(String[] args) {
        Avg obj = new Avg(90,70,80);
        obj.average();
        obj.display();
    }
}