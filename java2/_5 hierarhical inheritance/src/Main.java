class A
{
    void input()
    {
        System.out.println("Enter your name");
    }
}
class B extends A
{
    void Show(){
        System.out.println("My name is satya");
    }
}
class C extends A
{
    void Show(){
        System.out.println("My name is Chapriee");
    }
}
class Demo
{
    public static void main(String[] args) {
        B r=new B();
        C r2=new C();

        r.input();  r.Show();
        r2.input();  r2.Show();
    }
}