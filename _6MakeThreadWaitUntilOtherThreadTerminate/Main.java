package _6MakeThreadWaitUntilOtherThreadTerminate;

public class Main {
    public static void main() {
        int[] marks = new int[10];
        Thread marksThread = new Thread(new Marks(marks));
        Thread avgThread = new Thread(new Average(marks));
        marksThread.start();
        avgThread.start();
    }
}
