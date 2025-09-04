package LockDemo;

import java.util.concurrent.locks.ReentrantLock;

public class BankingSystem {

    private int bal=1000;

    private final ReentrantLock rl= new ReentrantLock();

    public void withdraw(String threadName,  int amount){
        System.out.println(threadName+"Trying to withdraw"+amount);


        if(rl.tryLock()){
            rl.lock();
            System.out.println(threadName + "has acquired the lock ");

            try{
                if(amount<=bal){
                    Thread.sleep(2000);
                    bal=bal-amount;
                    System.out.println(threadName+"Withdrawn : " + amount+"Remaining :"+bal);

                }
                else {
                    System.out.println(threadName+"insufficient balance");
                }
            }
            catch (Exception e) {
                throw new RuntimeException(e);
            }
            finally {
                rl.unlock();
            }
        }
        else{
            System.out.println("going out "+threadName);
        }


    }
}
