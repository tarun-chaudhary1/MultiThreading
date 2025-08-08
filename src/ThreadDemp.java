class MyThread extends Thread{

    @Override
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println("child thread");
        }
        System.out.println(Thread.currentThread().getName());
    }
}


public class ThreadDemp {
    public static void main(String[] args) {

        MyThread t=new MyThread();
        t.run();

        for(int i=0;i<5;i++){
            System.out.println("parent");
        }
    }
}
