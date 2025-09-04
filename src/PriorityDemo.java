class MyThread1 extends Thread{

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getPriority());
    }
}


public class PriorityDemo {
    public static void main(String[] args) {

        MyThread1 t=new MyThread1();
        t.setPriority(Thread.MIN_PRIORITY);

        MyThread1 t1=new MyThread1();

        t1.setPriority(Thread.MAX_PRIORITY);

        t.start();
        t1.start();
    }
}
