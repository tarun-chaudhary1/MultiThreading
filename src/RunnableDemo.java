
class MyTask implements Runnable{

    @Override
    public void run() {
        System.out.println("Runnable......");
    }
}


public class RunnableDemo {
    public static void main(String[] args) {

        MyTask s=new MyTask();
//        Thread t= new Thread(new MyTask());
        Thread t= new Thread(s);

    t.start();
    }



}
