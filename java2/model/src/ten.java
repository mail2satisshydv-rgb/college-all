//thread1 to display 1to10 and thread2 display 11-20
class tha extends Thread
{
    public void run(){
        int i;
        for(i=1;i<=10;i++)
        {
            System.out.println("Thread1 =" +i);
        }
    }
}

class thread
{
    public static void main(String[] args) {
        tha t1 = new tha();

        t1.start();
    }
}