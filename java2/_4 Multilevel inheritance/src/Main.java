class A
{
    int a,b,c;
    void add(){
        a = 10; b=20;
        c = a+b;
        System.out.println("addition of two numbers: "+c);
    }
    void sub(){
        a = 10; b=20;
        c = a-b;
        System.out.println("subtraction of two numbers: "+c);
    }
}
class B extends A{
    void mul(){
        a = 10; b=20;
        c = a*b;
        System.out.println("Multiplication of two numbers: "+c);
    }void div(){
        a = 10; b=2;
        c = a/b;
        System.out.println("Division of two numbers: "+c);
    }
}
class C extends B{
    void rem(){
        a=10; b=3;
        c=a%b;
        System.out.println("Remainder of two numbers: "+c);
    }
}
class Test
{
    public static void main(String[] args) {
        C r=new C();
        r.add(); r.sub(); r.mul(); r.div(); r.rem();
    }
}