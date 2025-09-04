package LockDemo;

public class bankSys {

    public static void main(String[] args) {

        BankingSystem account=new BankingSystem();

        Runnable t1=()->account.withdraw("wife",500);
        Runnable t2=()->account.withdraw("papa",500);
        Runnable t3=()->account.withdraw("beta",5);

        new Thread(t1).start();
        new Thread(t2).start();
        new Thread(t3).start();
    }
}
