// priority of threads
class thi extends Thread
{
    public void run(){
        int i;
        for(i=1;i<=10;i++)
        {
            System.out.println("Thread 1="+i);
        }
    }
}

class thii extends Thread
{
    public void run(){
        int i;
        for(i=11;i<=20;i++)
        {
            System.out.println("Thread 2="+i);
        }
    }
}

class thread4
{
    public static void main(String[] args) {
        thi t1 = new thi();
        thii t2 = new thii();

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
    }
}
