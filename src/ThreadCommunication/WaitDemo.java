package ThreadCommunication;

public class WaitDemo {
    public static void main(String[] args) throws InterruptedException {

        Thread1 a1=new Thread1();

        a1.start();
        synchronized (a1){
            System.out.println("Main thread start");
            a1.wait();
            System.out.println("Main thread cal.......");
            System.out.println("Total : " + a1.total);
        }
    }
}

class Thread1 extends  Thread{
    int total=0;
    @Override
    public void run() {
        synchronized (this) {


            System.out.println("Child thread is start");
            for (int i = 1; i <= 100; i++) {
                total = total + i;
            }
            this.notify();
            System.out.println("Child thread notifying........");
        }
    }
}
