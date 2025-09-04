package Synchronized;

public class MyThread extends Thread{

    TablePrint table;

    MyThread(TablePrint table){
        this.table=table;
    }

    @Override
    public void run() {
        table.table(5);
    }
}
