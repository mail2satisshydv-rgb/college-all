import java.util.*;
class hp
{
    public static void main(String[] args) {
        String s1 = " ";
        int i,l,j;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any text");
        s1 = sc.next();
        l = s1.length();
        for(i=0;i<l;i++){
            for(j=0;j<=i;j++){
                System.out.print(s1.charAt(j));
            }
            System.out.println(); //this will print new line
        }
    }
}
