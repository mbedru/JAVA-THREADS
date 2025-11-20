package Multithreading;

public class _3ThreadWithImplementsRunnable implements Runnable {
    private int threadNumber;
    _3ThreadWithImplementsRunnable(int threadNumber) {
        this.threadNumber = threadNumber;
    }
    @Override
    public void run() {
        for(int i=1; i<5; i++) {
            System.out.println(i + " from thread " + threadNumber);
            try{
                Thread.sleep(1000);
            } catch(Exception e) {}
        }
    }
}
