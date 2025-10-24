//public class Main {
//    public static void main(String[] args) {
//        System.out.println("Hello world!");
//    }
//}

import java.util.*;
class among
{
    public static void main(String[] args)
    {
        int a,b,c;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter three number:");

        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        if((a>b)&&(a>c))
        {
            System.out.println("A is greater ="+a);
        }
        else if(b>c){
            System.out.println("b is greater ="+b);
        }
        else{
            System.out.println("c is greater="+c);
        }
    }
}