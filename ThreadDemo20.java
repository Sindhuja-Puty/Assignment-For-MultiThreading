class Message {
    synchronized void showMessage(String msg) {

        System.out.println(msg);

        notifyAll();
    }

    synchronized void waitForMessage() {

        try {
            wait();

            System.out.println("Message Received");
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}

public class ThreadDemo20 {
    public static void main(String[] args) {

        Message m = new Message();

        Thread t1 = new Thread(() -> {
            m.waitForMessage();
        });

        Thread t2 = new Thread(() -> {
            m.showMessage("Hello Thread");
        });

        t1.start();
        t2.start();
    }
}
