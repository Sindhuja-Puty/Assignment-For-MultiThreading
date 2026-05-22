class MyThread1 extends Thread{
    public void run(){
        for(int i=1; i<=5;i++){
            System.out.println(getName() + " : " +i);
        }
    }
}
public class ThreadDemo5{
    public static void main(String[] args) {
        MyThread1 th1 = new MyThread1();
        MyThread1 th2 = new MyThread1();
        MyThread1 th3 = new MyThread1();

        th1.start();
        th2.start();
        th3.start();
    }
}
