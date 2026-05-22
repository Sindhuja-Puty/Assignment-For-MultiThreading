class ChildThread extends Thread{
    public void run(){
        for(int i=1; i <= 5; i++){
            System.out.println("Child Thread: "+i);
        }
    }
}
public class ThreadDemo4{
    public static void main(String[] args) {
        ChildThread ct = new ChildThread();
        ct.start();
        for(int i=1; i <= 5; i++){
            System.out.println("Main Thread: "+i);
        }
    }
}