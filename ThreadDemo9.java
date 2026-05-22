class YieldThread extends Thread{
    public void run(){
        for(int i=1; i<=5; i++){
            System.out.println(Thread.currentThread().getName());
            Thread.yield();
        }
    }
}
public class ThreadDemo9{
    public static void main(String[] args) {
        YieldThread yt = new YieldThread();
        yt.start();
        for(int i=1; i<=5; i++){
            System.out.println(Thread.currentThread().getName());
        }
    }
}
