//one thread will display even no and other odd from 1 to 20
class th1 extends Thread
{
    public void run(){
        int i;
        for(i=1;i<=20;i++)
            if(i%2==0)
            {
                System.out.println("even =" +i);
            }
    }
}

class th2 extends Thread
{
    public void run(){
        int i;
        for(i=1;i<=20;i++)
            if(i%2!=0)
            {
                System.out.println("odd =" +i);
            }
    }
}

class th
{
    public static void main(String[] args) {
        th1 t1 = new th1();
        th2 t2 = new th2();

        t1.start();
        t2.start();
    }
}