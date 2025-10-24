//public class Main {
//    public static void main(String[] args) {
//        System.out.println("Hello world!");
//    }

import java.util.*;
class edge
{
    public static void main(String[] args)
    {

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = sc.nextInt();

        if (age >= 0 && age <= 12) {
            System.out.println("Child");
        } else if (age >= 13 && age <= 19) {
            System.out.println("Teen");
        } else if (age >= 20 && age <= 59) {
            System.out.println( "Adult");
        } else if (age > 60) {
            System.out.println( "Senior");
        }
    }
}