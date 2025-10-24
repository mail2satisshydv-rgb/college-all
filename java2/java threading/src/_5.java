//multithreading by implementing runnable interface
class A5 implements Runnable{
    public void run()
    {
        for(int i=1;i<=5;i++)
        {
            System.out.println("This is my child thread");
        }
    }
}

class B5{
    public static void main(String[] args) {
        A5 r = new A5();
        Thread t = new Thread(r);
        t.start();
        for(int i=1;i<=5;i++)
        {
            System.out.println("This is main thread");
        }
    }
}

