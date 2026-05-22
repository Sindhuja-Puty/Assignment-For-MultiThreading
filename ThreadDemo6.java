class PriorityThread extends Thread{
    public void run(){
        System.out.println(getName() + "Priority: "+getPriority());
    }
}
public class ThreadDemo6{
    public static void main(String[] args) {
        PriorityThread pt1 = new PriorityThread();
        PriorityThread pt2 = new PriorityThread();

        pt1.setPriority(Thread.MIN_PRIORITY);
        pt2.setPriority(Thread.MAX_PRIORITY);

        pt1.start();
        pt2.start();
    }
}
