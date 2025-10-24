//this piece of code is all about defining thread or child thread
class A extends Thread
{
    public void run()
    {
        for(int i=1; i<=5; i++){
            System.out.println("Satish");
        }
    }
}
//now we make object of thread
//under main method main thread is defined
class B
{
    public static void main(String[] args) {
        A t = new A();
        t.start();
        for(int i=1; i<=5; i++){
            System.out.println("Yadav");
        }
    }
}