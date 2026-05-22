public class ThreadDemo7{
    public static void main(String[] args) {
        Thread t = Thread.currentThread();
        System.out.println("ThreadName: "+t.getName());
        System.out.println("Thread ID: "+t.getId());
        System.out.println("Priority: "+t.getPriority());
        System.out.println("Thread Group: "+t.getThreadGroup().getName());
    }
}
