class JoinThread extends Thread{

    @Override
    public void run() {
        for(int i=1;i<=6;i++){
            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("child Thread"+i);
        }
    }
}

public class JoinDemo {
    public static void main(String[] args) throws InterruptedException {
        JoinThread t1=new JoinThread();

        t1.start();
        t1.join();
        for(int i=1;i<=6;i++){
            System.out.println("parent thread");
        }
    }
}
