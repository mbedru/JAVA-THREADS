package _6MakeThreadWaitUntilOtherThreadTerminate;
import java.lang.Runnable;
public class Average implements Runnable{
    int[] marks;
    int sum = 0;
    public Average(int[] marks) {
        this.marks = marks;
    }

    public void run() {
        for(int i=0; i<10; i++) {
            System.out.println("Adding mark: "+ marks[i]);
            sum += marks[i];
        }
        System.out.println("Average " + sum/10);
    }
}
//47.36, 46.02