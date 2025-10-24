class A
{
    int a; String name;
    A()
    {
        a=0; name=null;
    }
    void show()
    {
        System.out.print(a+" "+name);
    }
}
//class A ka hame object bnana hoga,.  main method yani psvm ka andar hum object bnaynge class a ka
class B
{
    public static void main(String[] args) {
        A ref=new A();
        ref.show();
    }
}