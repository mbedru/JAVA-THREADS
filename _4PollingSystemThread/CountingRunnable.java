package _4PollingSystemThread;

public class CountingRunnable implements Runnable {
    
    private Design d;
    protected boolean doStop = false; //to be used

    public CountingRunnable(Design d) {
        this.d = d;
    }
    @Override
    public void run() {
        System.out.println("Design " + d.getName() + " has " + d.getVotes().size() + " votes");
    }
}
