package Synchronized;

public class TablePrint {

    synchronized void table(int n ){

    for(int i=1;i<=5;i++){
        System.out.println(Thread.currentThread().getName() + " : " +(n*i));

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    }
}
