import java.util.*;
class greatest{
    public static void main(String[] args) {

        int a,b,c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three number");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        if((a>b)&&(a>c)){
            System.out.println("A is greatest:"+a);
        }
        else if((b>a)&&(b>c)){
            System.out.println("B is greatest:"+b);
        }
        else{
            System.out.println("C is greatest:"+c);
        }
    }
}