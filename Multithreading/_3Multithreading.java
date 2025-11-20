package Multithreading;

public class _3Multithreading {
    
    public static void main(String args[]) {
        //1. using extends Thread class (disadvantage is you will not be able to extend another class in java)
        for(int i=0; i<=3; i++){
            _3ThreadWithExtendsThread t = new _3ThreadWithExtendsThread(i);
            //  t.start(); 
        }
        System.out.println("-----with implements Runnable-------");
        //even if we stop the main method thread they will continue, since they are user(non-daemon) threads
        // throw new RuntimeException("main method exception");

        //2. using implements Runnable interface
        for(int i=0; i<=3; i++){
            _3ThreadWithImplementsRunnable tInterface = new _3ThreadWithImplementsRunnable(i);
            Thread t1 = new Thread(tInterface);
            t1.start();
            try {
                t1.join(); //like without thread, it waits for the first thread to finish, instead or working parallel
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
}

