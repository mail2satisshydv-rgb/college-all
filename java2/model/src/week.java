import java.util.*;
class day{
    public static void main(String[] args) {
        int day;


        System.out.println("1 Sunday");
        System.out.println("2 Monday");
        System.out.println("3 Tuesday");
        System.out.println("4 Wednesday");
        System.out.println("5 Thursday");
        System.out.println("6 Friday");
        System.out.println("7 Saturday");
        System.out.println("8 Exit");


        Scanner sc=new Scanner(System.in);
        System.out.println("enter the day value");
        day=sc.nextInt();

        switch (day) {
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
            case 8:
                break;
            default:
                System.out.println("Invalid choice");
        }
    }
}
