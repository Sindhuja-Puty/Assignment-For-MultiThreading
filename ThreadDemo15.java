class Display {
    void show(String msg) {

        synchronized(this) {
            for(int i=1; i<=5; i++) {
                System.out.println(msg);
            }
        }
    }
}

public class ThreadDemo15 {
    public static void main(String[] args) {

        Display d = new Display();

        Thread t1 = new Thread(() -> d.show("Hello"));
        Thread t2 = new Thread(() -> d.show("Welcome"));

        t1.start();
        t2.start();
    }
}
