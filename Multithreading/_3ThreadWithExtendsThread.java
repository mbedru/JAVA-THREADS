package Multithreading;

public class _3ThreadWithExtendsThread extends Thread {
    private int threadNumber;
    _3ThreadWithExtendsThread(int threadNumber) {
        this.threadNumber = threadNumber;
    }
    @Override
    public void run() {
        for(int i=1; i<=5; i++) {
            System.out.println(i + " from ThreadNumber " + threadNumber);
            // if(threadNumber == 3) { throw new RuntimeException("-----ExThread Exception-----");}
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {}
        }
    }
}