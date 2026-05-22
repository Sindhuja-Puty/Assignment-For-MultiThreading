class DemoThread extends Thread{
    public void run(){
        System.out.println("Thread is Running");
    }
}
public class ThreadDemo3{
    public static void main(String[] args) {
        DemoThread dt = new DemoThread();
        dt.run();
        dt.start();
    }
}
