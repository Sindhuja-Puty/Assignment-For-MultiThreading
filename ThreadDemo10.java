class JoinThread extends Thread{
    public void run(){
        for(int i=1; i<=5; i++){
            System.out.println(i);
        }
    }
}
public class ThreadDemo10{
    public static void main(String[] args) throws Exception {
        JoinThread jt = new JoinThread();
        jt.start();
        jt.join();
        System.out.println("Main Thread Executed after child thread");
    }
}
