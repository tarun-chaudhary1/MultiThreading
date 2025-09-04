package Synchronized;

public class TestSync {
    public static void main(String[] args) throws InterruptedException {
        TablePrint t =new TablePrint();

        MyThread t1=new MyThread(t);
        MyThread t2=new MyThread(t);

        System.out.println("Welcome to thread");
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("We are done......");
    }
}
