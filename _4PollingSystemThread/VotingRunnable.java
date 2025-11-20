package _4PollingSystemThread;

public class VotingRunnable implements Runnable {
    
    private Design d;
    protected boolean doStop = false; //to be used

    public VotingRunnable(Design d) {
        this.d = d;
    }
    @Override
    public void run() {
        System.out.println("Voting going on for design " + d.getName());
        d.getVotes().add(1L);
    }
}
