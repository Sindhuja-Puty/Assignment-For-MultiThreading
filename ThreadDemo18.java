class InterruptThread extends Thread {
    public void run() {
        try {
            Thread.sleep(5000);

            System.out.println("Thread Completed");
        }
        catch(InterruptedException e) {
            System.out.println("Thread Interrupted");
        }
    }
}

public class ThreadDemo18 {
    public static void main(String[] args) {

        InterruptThread t = new InterruptThread();

        t.start();

        t.interrupt();
    }
}
