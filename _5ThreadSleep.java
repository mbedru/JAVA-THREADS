public class _5ThreadSleep {
    
    public static void main(String args[]) {
        for(int i=1; i<=10; i++) {
            System.out.println("count is " + i);
            if(i==5) {
                System.out.println("The thread is sleeping for 2 seconds");
                try{
                    Thread.sleep(2000);
                } catch(InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}