package _4PollingSystemThread2;

public class VotingRunnable implements Runnable {
    
    private Design d;
    protected boolean doStop = false; 
    public VotingRunnable(Design d) {
        this.d = d;
    }
    @Override
    public void run() {
        while (!doStop){
            System.out.println("Voting going on for design " + d.getName());
            d.getVotes().add(1L);
            Double sleepFor = Math.random() * 1000;
            // Pause the thread for sleepFor amount of time
            try{
                Thread.sleep(sleepFor.longValue());
            } catch(InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
