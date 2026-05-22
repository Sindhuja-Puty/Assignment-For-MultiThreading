class Test {
    synchronized static void display(String msg) {
        for(int i=1; i<=5; i++) {
            System.out.println(msg);
        }
    }
}

public class ThreadDemo16 {
    public static void main(String[] args) {

        Thread t1 = new Thread(() -> Test.display("Thread 1"));
        Thread t2 = new Thread(() -> Test.display("Thread 2"));

        t1.start();
        t2.start();
    }
}
