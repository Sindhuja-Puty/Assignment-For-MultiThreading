class StateThread extends Thread{
    public void run(){
        try{
            Thread.sleep(2000);
        }
        catch(Exception e){

        }
    }
}
public class ThreadDemo12{
    public static void main(String[] args) {
        StateThread st = new StateThread();
        System.out.println(st.getState());
        st.start();
        System.out.println(st.getState());
    }
}
