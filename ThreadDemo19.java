class Company {
    int n;
    boolean valueSet = false;

    synchronized void produce(int n) {

        if(valueSet) {
            try {
                wait();
            }
            catch(Exception e) {
            }
        }

        this.n = n;

        System.out.println("Produced: " + n);

        valueSet = true;

        notify();
    }

    synchronized void consume() {

        if(!valueSet) {
            try {
                wait();
            }
            catch(Exception e) {
            }
        }

        System.out.println("Consumed: " + n);

        valueSet = false;

        notify();
    }
}

public class ThreadDemo19 {
    public static void main(String[] args) {

        Company c = new Company();

        Thread producer = new Thread(() -> {
            for(int i=1; i<=5; i++) {
                c.produce(i);
            }
        });

        Thread consumer = new Thread(() -> {
            for(int i=1; i<=5; i++) {
                c.consume();
            }
        });

        producer.start();
        consumer.start();
    }
}
