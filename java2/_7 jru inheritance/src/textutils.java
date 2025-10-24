import java.util.*;  //we take this so that we can use scanner function
class wbc
{
    public static void main(String[] args) {
        String s1 = " ";
        int l,i,w,c,b;
        b=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any line of text");
        s1 = sc.nextLine();
        l = s1.length();
        for(i=0;i<l;i++){
            if(s1.charAt(i) == ' '){
                b++;
            }
        }
        w = b+1;
        c = l-b;
        System.out.println("Total number of spaces ="+b);
        System.out.println("Total number of words ="+w);
        System.out.println("Total number of characters ="+c);

    }
}