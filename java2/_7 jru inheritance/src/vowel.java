import java.util.*;
class vowel1
{
    public static void main(String[] args) {

        String s1 = " ";
        int l,i,v = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any string");
        s1 = sc.next();
       l = s1.length();
        s1 = s1.toUpperCase();
        for(i=0;i<l;i++){
            if((s1.charAt(i) == 'A') || (s1.charAt(i) == 'E')|| (s1.charAt(i) == 'O')
                    || (s1.charAt(i) == 'U') || (s1.charAt(i) == 'I'))
            {
                v++;
            }
        }
         System.out.println("Total vowel =" +v);
    }
}
