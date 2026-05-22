class SleepThread extends Thread{
    public void run(){
        try{
            for(int i=1; i<=5; i++){
                System.out.println(i);
                Thread.sleep(1000);
            }
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
public class ThreadDemo8{
    public static void main(String[] args) {
        SleepThread st = new SleepThread();
        st.start();
    }
}
