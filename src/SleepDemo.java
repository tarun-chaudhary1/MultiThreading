class SleepThread extends Thread{

    @Override
    public void run() {
        for(int i=1;i<=10;i++){

            System.out.println(getName() + " --- "+ i);
            try {
                sleep(2000);
            }
            catch (InterruptedException e) {
                System.out.println("Interrupted Exception");;
            }
        }
    }
}

public class SleepDemo {
    public static void main(String[] args) {

        SleepThread t1= new SleepThread();
        SleepThread t2= new SleepThread();

        t1.setName("Child1");
        t2.setName("Child2");
        t1.start();
        t2.start();
    }
}
