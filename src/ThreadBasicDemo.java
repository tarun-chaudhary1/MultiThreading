class ChildThread extends Thread{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
    }
}

public class ThreadBasicDemo {

    public static void main(String[] args) {
        Thread t=Thread.currentThread();
        t.setName("Parent Thread");
        System.out.println(" Thread"+Thread.currentThread().getName());

        ChildThread t1=new ChildThread();
        t1.setName("Child Thread");
        t1.start();
    }
}
